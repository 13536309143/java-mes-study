"""Check notebook structure and local links without executing note contents."""
from __future__ import annotations

import datetime as dt
import json
import os
from pathlib import Path
import re
import sys
from urllib.parse import unquote

ROOT = Path(__file__).resolve().parents[4]
RESOURCES = Path(__file__).resolve().parents[2] / '学习资料'
TEMPLATES = Path(__file__).resolve().parents[1] / 'templates'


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
            if target.startswith('#') or re.match(r'^(https?://|mailto:|data:)', target):
                continue
            target = unquote(target.split('#', 1)[0])
            if not target:
                continue
            # Source links are filled in when creating a chapter.
            if path == TEMPLATES / 'chapter-note.md' and target == '{{source}}':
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
    progress = (RESOURCES / 'progress.md').read_text(encoding='utf-8')
    if not weeks:
        errors.append('No weekly directories found')
    chapters = 0
    for week in weeks:
        if not week.is_dir() or not re.fullmatch(r'week-\d{2,4}_[\d.-]+', week.name):
            errors.append(f'{week.relative_to(ROOT)}: invalid week directory')
            continue
        number = int(week.name.split('_')[0][5:])
        if number < 1 or week.name != f'week-{number:02d}_{period(number)}':
            errors.append(f'{week.name}: invalid weekly dates')
            continue
        for page in ['2、整理笔记/README.md', '2、整理笔记/plan.md', '1、自己笔记/review.md']:
            page_path = week / page
            if page_path.is_file() and period(number) not in page_path.read_text(encoding='utf-8'):
                errors.append(f'{week.name}/{page}: missing date range')
        expected = {'1、自己笔记', '2、整理笔记', '3、练习代码', '4、完整代码'}
        for name in sorted(expected):
            if not (week / name).is_dir():
                errors.append(f'{week.name}: missing folder {name}')
        for child in week.iterdir():
            if child.name not in expected:
                errors.append(f'{week.name}: unexpected item {child.name}')
        original = week / '1、自己笔记'
        notes = week / '2、整理笔记'
        for required in ('2、整理笔记/README.md', '2、整理笔记/plan.md', '1、自己笔记/review.md',
                         '3、练习代码/README.md', '4、完整代码/README.md'):
            if not (week / required).is_file():
                errors.append(f'{week.name}: missing {required}')
        if not (notes / 'README.md').is_file() or not original.is_dir():
            continue
        week_index = (notes / 'README.md').read_text(encoding='utf-8')
        if f'[{period(number)}]({week.name}/2、整理笔记/README.md)' not in root_index:
            errors.append(f'README.md: missing {week.name} entry')
        index_link = os.path.relpath(notes / 'README.md', RESOURCES).replace(chr(92), '/')
        if f'({index_link})' not in progress:
            errors.append(f'progress.md: missing {week.name} entry')
        for section in ('3、练习代码', '4、完整代码'):
            if f'(../{section}/README.md)' not in week_index:
                errors.append(f'{week.name}: missing {section} link')
        if (notes / '周总结.docx').exists() and not (notes / '周总结.md').is_file():
            errors.append(f'{week.name}: missing 周总结.md')
        for name in ('周总结.md', '周总结.docx'):
            if (notes / name).is_file() and f'({name})' not in week_index:
                errors.append(f'{week.name}: missing {name} link')
        folders = {d.name for base in (original, notes) for d in base.iterdir()
                   if d.is_dir() and re.match(r'^\d', d.name)}
        for name in sorted(folders):
            chapter = notes / name
            raw_path = original / name / 'raw.md'
            chapters += 1
            if not re.fullmatch(r'\d{2,}-[a-z0-9]+(?:-[a-z0-9]+)*', name):
                errors.append(f'{chapter.relative_to(ROOT)}: invalid chapter directory')
            if f'(../1、自己笔记/{name}/raw.md)' not in week_index or f'({name}/note.md)' not in week_index:
                errors.append(f'{week.name}/2、整理笔记/README.md: missing navigation for {name}')
            if not raw_path.is_file() or not (chapter / 'note.md').is_file():
                errors.append(f'{week.name}/{name}: missing raw.md or note.md')
                continue
            try:
                raw = metadata(raw_path)
                note = metadata(chapter / 'note.md')
                chapter_id = note.get('id', '')
                if not re.fullmatch(r'W\d{2,}-C\d{2,}', chapter_id):
                    raise ValueError('invalid chapter ID')
                if not chapter_id.startswith(f'W{number:02d}-'):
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
                if not note.get('title') or not raw.get('title') or note.get('source') != f'../../1、自己笔记/{name}/raw.md':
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
