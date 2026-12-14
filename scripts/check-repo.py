"""Check notebook structure and local links without executing note contents."""
from __future__ import annotations

import datetime as dt
import json
import os
from pathlib import Path
import re
import sys
from urllib.parse import unquote

ROOT = Path(__file__).resolve().parent.parent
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
    for directory, subdirs, files in os.walk(ROOT):
        subdirs[:] = [name for name in subdirs if name not in SKIP]
        markdown.extend(Path(directory) / name for name in files if name.endswith('.md'))
    for path in markdown:
        content = path.read_text(encoding='utf-8-sig')
        # Ignore code blocks: links in template examples are not navigation.
        content = re.sub(r'^```[^\n]*\n.*?^```\s*$', '', content, flags=re.M | re.S)
        for match in re.finditer(r'!?\[[^\]\n]*\]\((<[^>]+>|[^)\n]+)\)', content):
            target = match[1].strip().strip('<>')
            if target.startswith('#') or re.match(r'^(https?://|mailto:|data:)', target):
                continue
            target = unquote(target.split('#', 1)[0])
            if not target:
                continue
            # This template is rendered inside a chapter next to its raw.md.
            if path == ROOT / 'templates/chapter-note.md' and target == 'raw.md':
                continue
            if re.match(r'^[A-Za-z]:[\\/]', target) or target.startswith('/'):
                errors.append(f'{path.relative_to(ROOT)}: use a repository-relative link')
                continue
            destination = (path.parent / target).resolve()
            if not destination.is_relative_to(ROOT):
                errors.append(f'{path.relative_to(ROOT)}: link leaves repository')
            elif not destination.exists():
                errors.append(f'{path.relative_to(ROOT)}: missing link target {target}')
            elif any(part in SKIP for part in destination.relative_to(ROOT).parts):
                errors.append(f'{path.relative_to(ROOT)}: public link points to ignored content')

    ids = set()
    weeks = sorted(ROOT.glob('week-*'))
    root_index = (ROOT / 'README.md').read_text(encoding='utf-8')
    progress = (ROOT / 'docs/progress.md').read_text(encoding='utf-8')
    if not weeks:
        errors.append('No weekly directories found')
    chapters = 0
    for week in weeks:
        if not week.is_dir() or not re.fullmatch(r'week-\d{2,}', week.name):
            errors.append(f'{week.relative_to(ROOT)}: invalid week directory')
            continue
        for required in ('README.md', 'plan.md', 'review.md', 'code/README.md'):
            if not (week / required).is_file():
                errors.append(f'{week.relative_to(ROOT)}: missing {required}')
        week_index = (week / 'README.md').read_text(encoding='utf-8') if (week / 'README.md').exists() else ''
        if f'({week.name}/README.md)' not in root_index:
            errors.append(f'README.md: missing {week.name} entry')
        if f'(../{week.name}/README.md)' not in progress:
            errors.append(f'docs/progress.md: missing {week.name} entry')
        if '(code/README.md)' not in week_index:
            errors.append(f'{week.name}: missing code link')
        if not (week / 'notes').is_dir():
            errors.append(f'{week.name}: missing notes folder')
            continue
        if (week / 'summary.docx').exists() and not (week / 'summary.md').is_file():
            errors.append(f'{week.name}: missing summary.md')
        for name in ('summary.md', 'summary.docx'):
            if (week / name).is_file() and f'({name})' not in week_index:
                errors.append(f'{week.name}: missing {name} link')
        for chapter in sorted((week / 'notes').iterdir()):
            if not chapter.is_dir() or not re.match(r'^\d', chapter.name):
                continue
            chapters += 1
            if not re.fullmatch(r'\d{2,}-[a-z0-9]+(?:-[a-z0-9]+)*', chapter.name):
                errors.append(f'{chapter.relative_to(ROOT)}: invalid chapter directory')
            if f'(notes/{chapter.name}/raw.md)' not in week_index or f'(notes/{chapter.name}/note.md)' not in week_index:
                errors.append(f'{week.relative_to(ROOT)}/README.md: chapter navigation missing')
            for required in ('raw.md', 'note.md'):
                if not (chapter / required).is_file():
                    errors.append(f'{chapter.relative_to(ROOT)}: missing {required}')
            if not (chapter / 'raw.md').exists() or not (chapter / 'note.md').exists():
                continue
            try:
                raw = metadata(chapter / 'raw.md')
                note = metadata(chapter / 'note.md')
                chapter_id = note.get('id', '')
                if not re.fullmatch(r'W\d{2,}-C\d{2,}', chapter_id):
                    raise ValueError('invalid chapter ID')
                if not chapter_id.startswith(f'W{week.name[5:]}-'):
                    raise ValueError('chapter ID belongs to another week')
                if chapter_id in ids:
                    raise ValueError('duplicate chapter ID')
                ids.add(chapter_id)
                if raw.get('id') != chapter_id + '-RAW':
                    raise ValueError('raw/note IDs do not match')
                if note.get('status') not in NOTE_STATUS or note.get('mastery') not in MASTERY:
                    raise ValueError('invalid note or mastery status')
                if raw.get('status') not in {'待记录', '已有记录'}:
                    raise ValueError('invalid raw status')
                if not note.get('title') or not raw.get('title') or note.get('source') != 'raw.md':
                    raise ValueError('title/source missing or invalid')
                if not re.fullmatch(r'\d{4}-\d{2}-\d{2}', note.get('updated', '')):
                    raise ValueError('invalid updated date format')
                dt.date.fromisoformat(note['updated'])
            except (ValueError, TypeError) as exc:
                errors.append(f'{chapter.relative_to(ROOT)}: {exc}')
    if errors:
        for error in errors:
            print(f'ERROR: {error}')
        print(f'FAILED: {len(errors)} problem(s)')
        return 1
    print(f'OK: {len(markdown)} Markdown files, {len(weeks)} weeks, {chapters} chapter pairs; local links and metadata valid.')
    return 0


if __name__ == '__main__':
    sys.exit(main())
