"""Check notebook structure and local links without executing note contents."""
from __future__ import annotations

import datetime as dt
import os
from pathlib import Path
import re
import sys
from urllib.parse import unquote
from zipfile import BadZipFile, ZipFile

ROOT = Path(__file__).resolve().parents[3]


def period(number: int) -> str:
    monday = dt.date(2026, 12, 7) + dt.timedelta(weeks=number - 1)
    return '-'.join(f'{d.year}.{d.month}.{d.day}' for d in (monday, monday + dt.timedelta(days=6)))

SKIP = {'.git', '.local', 'build', 'target', 'out', '__pycache__', '.venv', '.idea', '.vscode'}
ORIGINALS = {1: '12.7.docx', 2: '12.14.docx'}


def check_original(week: Path, number: int, errors: list[str]) -> int:
    folder = week / '1-personal-notes'
    if not folder.is_dir():
        return 0
    items = [p for p in folder.iterdir() if not p.name.startswith('~$')]
    expected = ORIGINALS.get(number)
    if expected is None and len(items) == 1 and items[0].name == '.gitkeep':
        return 0
    if len(items) != 1 or not items[0].is_file() or items[0].suffix.lower() != '.docx':
        errors.append(f'{folder.relative_to(ROOT)}: keep only the original Word file or an empty-week .gitkeep')
        return 0
    path = items[0]
    if expected and path.name != expected:
        errors.append(f'{folder.relative_to(ROOT)}: expected {expected}')
    try:
        with ZipFile(path) as doc:
            if 'word/document.xml' not in doc.namelist() or doc.testzip() is not None:
                errors.append(f'{path.relative_to(ROOT)}: invalid Word document')
    except (OSError, BadZipFile):
        errors.append(f'{path.relative_to(ROOT)}: unreadable Word document')
    return 1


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

    originals = 0
    layout = {'1-personal-notes', '2-study-notes', '3-practice-code', '4-complete-code'}
    weeks = sorted(ROOT.glob('week-*'))
    root_index = (ROOT / 'README.md').read_text(encoding='utf-8')
    for n in ORIGINALS:
        if not (ROOT / f'week-{n:02d}_{period(n)}').is_dir():
            errors.append(f'Missing original week {n}')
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
        originals += check_original(week, n, errors)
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
    print(f'OK: {len(weeks)} weeks, {len(markdown)} Markdown files, {originals} originals. Links and layout valid.')
    return 0


if __name__ == '__main__':
    sys.exit(main())
