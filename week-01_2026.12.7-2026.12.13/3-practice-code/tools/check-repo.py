"""Check notebook structure and local links without executing note contents."""
from __future__ import annotations

import datetime as dt
import json
import os
from pathlib import Path
import re
import sys
from urllib.parse import unquote

ROOT = Path(__file__).resolve().parents[3]


def period(number: int) -> str:
    monday = dt.date(2026, 12, 7) + dt.timedelta(weeks=number - 1)
    return '-'.join(f'{d.year}.{d.month}.{d.day}' for d in (monday, monday + dt.timedelta(days=6)))

SKIP = {'.git', '.local', 'build', 'target', 'out', '__pycache__', '.venv', '.idea', '.vscode'}
NOTE_STATUS = {'待整理', '整理中', '待本人复核', '已复核'}
MASTERY = {'待验证', '学习中', '已验证'}


def metadata(path: Path) -> dict[str, str]:
    content = path.read_text(encoding='utf-8-sig')
    if not content.startswith('---\n'):
        raise ValueError('missing YAML front matter')
    body, separator, _ = content[4:].partition('\n---\n')
    if not separator:
        raise ValueError('unclosed YAML front matter')
    values = {}
    for line in body.splitlines():
        key, colon, value = line.partition(':')
        if not colon or not key.strip() or key.strip() in values:
            raise ValueError('invalid or duplicate metadata field')
        value = value.strip()
        values[key.strip()] = json.loads(value) if value.startswith('"') else value
    return values


def main() -> int:
    errors = []
    markdown = []
    for entry in ROOT.iterdir():
        if entry.name not in {'.git', 'AGENTS.md', 'README.md'} and not entry.name.startswith('week-'):
            errors.append(f'Unexpected root item: {entry.name}')
    for directory, subdirs, files in os.walk(ROOT):
        subdirs[:] = [name for name in subdirs if name not in SKIP]
        markdown.extend(Path(directory) / name for name in files if name.endswith('.md'))
    for path in markdown:
        content = path.read_text(encoding='utf-8-sig')
        # Ignore code blocks: links in template examples are not navigation.
        content = re.sub(r'^```[^\n]*\n.*?^```\s*$', '', content, flags=re.M | re.S)
        for match in re.finditer(r'!?\[[^\]\n]*\]\((<[^>]+>|[^)\n]+)\)', content):
            target = match[1].strip().strip('<>')
            if re.match(r'^(https?://|mailto:|data:)', target):
                continue
            target, _, anchor = unquote(target).partition('#')
            if re.match(r'^[A-Za-z]:[\\/]', target) or target.startswith('/'):
                errors.append(f'{path.relative_to(ROOT)}: use a repository-relative link')
                continue
            destination = (path.parent / target).resolve() if target else path
            if not destination.is_relative_to(ROOT):
                errors.append(f'{path.relative_to(ROOT)}: link leaves repository')
            elif not destination.exists():
                errors.append(f'{path.relative_to(ROOT)}: missing link target {target}')
            elif any(part in SKIP for part in destination.relative_to(ROOT).parts):
                errors.append(f'{path.relative_to(ROOT)}: public link points to ignored content')

            elif anchor and destination.suffix == '.md' and destination.is_file():
                if f'id="{anchor}"' not in destination.read_text(encoding='utf-8-sig'):
                    errors.append(f'{path.relative_to(ROOT)}: missing anchor {anchor}')

    ids = set()
    layout = {'1-personal-notes', '2-study-notes', '3-practice-code', '4-complete-code'}
    weeks = sorted(ROOT.glob('week-*'))
    root_index = (ROOT / 'README.md').read_text(encoding='utf-8')
    for week in weeks:
        match = re.fullmatch(r'week-(\d{2,4})_[\d.-]+', week.name)
        if not match or not week.is_dir():
            errors.append(f'{week.name}: unexpected name')
            continue
        n = int(match[1])
        if n < 1 or week.name != f'week-{n:02d}_{period(n)}':
            errors.append(f'{week.name}: incorrect date')
            continue
        if set(p.name for p in week.iterdir()) != layout:
            errors.append(f'{week.name}: check weekly layout')
        for name in layout:
            directory = week / name
            if not directory.is_dir() or not any(directory.iterdir()):
                errors.append(f'{week.name}/{name}: missing directory or .gitkeep')
                continue
            keep = directory / '.gitkeep'
            if keep.exists() and (not keep.is_file() or keep.stat().st_size):
                errors.append(f'{keep.relative_to(ROOT)}: expected empty .gitkeep')
        for path in (week / '1-personal-notes').glob('*/raw.md'):
            try:
                raw = metadata(path)
                key = raw.get('id', '')
                if not re.fullmatch(f'W{n:02d}-C[0-9]{{2,}}-RAW', key) or key in ids:
                    raise ValueError('duplicate or invalid raw ID')
                ids.add(key)
                if raw.get('status') not in {'待记录', '已有记录'}:
                    raise ValueError('invalid status')
            except (ValueError, TypeError) as exc:
                errors.append(f'{path.relative_to(ROOT)}: {exc}')
        folder = week / '2-study-notes'
        if not folder.is_dir():
            continue
        stem = f'week-{n:02d}-java-notes'
        files = {p.name for p in folder.iterdir() if p.name != '.gitkeep' and not p.name.startswith('~$')}
        if not files:
            continue
        expected = {stem + ext for ext in ('.md', '.html', '.docx')}
        if files != expected:
            errors.append(f'{week.name}: expected one weekly book in three formats')
            continue
        book = folder / (stem + '.md')
        if book.relative_to(ROOT).as_posix() not in root_index:
            errors.append(f'{week.name}: missing book link')
        text = book.read_text(encoding='utf-8')
        if period(n) not in text or '<a id="toc">' not in text:
            errors.append(f'{week.name}: check date and contents')
        anchors = re.findall(r'<a id="(\w+)">', text)
        if len(set(anchors)) != len(anchors):
            errors.append(f'{week.name}: duplicate anchors')
        html = (folder / (stem + '.html')).read_text(encoding='utf-8')
        if any(f'id="{anchor}"' not in html for anchor in anchors):
            errors.append(f'{week.name}: HTML index differs from Markdown')
    if errors:
        for error in errors:
            print(f'ERROR: {error}')
        return 1
    print(f'OK: {len(weeks)} weeks, {len(markdown)} Markdown files, {len(ids)} originals. Links and layout valid.')
    return 0


if __name__ == '__main__':
    sys.exit(main())
