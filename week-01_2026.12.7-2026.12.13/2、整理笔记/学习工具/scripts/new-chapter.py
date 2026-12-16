"""Create a chapter from templates and update indexes; never overwrite notes."""
from __future__ import annotations

import argparse
import datetime as dt
import json
from pathlib import Path
import re
import sys

ROOT = Path(__file__).resolve().parents[4]
RESOURCES = Path(__file__).resolve().parents[2] / '学习资料'
TEMPLATES = Path(__file__).resolve().parents[1] / 'templates'


def period(number: int) -> str:
    monday = dt.date(2026, 12, 7) + dt.timedelta(weeks=number - 1)
    return '-'.join(f'{d.year}.{d.month}.{d.day}' for d in (monday, monday + dt.timedelta(days=6)))



def render(template: str, chapter_id: str, title: str, date: str) -> str:
    # YAML titles are JSON-quoted; Markdown headings retain the original title.
    template = template.replace('title: {{title}}：原始笔记', 'title: ' + json.dumps(title + '：原始笔记', ensure_ascii=False))
    template = template.replace('title: {{title}}', 'title: ' + json.dumps(title, ensure_ascii=False))
    return template.replace('{{id}}', chapter_id).replace('{{title}}', title).replace('{{date}}', date)


def create_chapter(week: int, slug: str, title: str) -> Path:
    if week < 1 or week > 9999 or not re.fullmatch(r'[a-z0-9]+(?:-[a-z0-9]+)*', slug):
        raise ValueError('Week must be 1..9999; slug must use lowercase letters, digits and hyphens.')
    title = title.strip()
    if not title or any(c in title for c in '\r\n') or len(title) > 120:
        raise ValueError('Title must be a nonempty single line of at most 120 characters.')
    span = period(week)
    week_name = f'week-{week:02d}_{span}'
    if any(p.name != week_name for p in ROOT.glob(f'week-{week:02d}_*')):
        raise ValueError('Existing week has conflicting dates.')
    week_dir = ROOT / week_name
    notes = week_dir / '2、整理笔记'
    originals = week_dir / '1、自己笔记'
    root_index_path = ROOT / 'README.md'
    root_index = root_index_path.read_text(encoding='utf-8')
    if root_index.count('<!-- weeks:end -->') != 1:
        raise ValueError('Global week index marker missing or duplicated.')
    numbers = []
    for base in (originals, notes):
        if not base.exists():
            continue
        for folder in base.iterdir():
            match = re.fullmatch(r'(\d{2,})-(.+)', folder.name)
            if folder.is_dir() and match:
                numbers.append(int(match[1]))
                if match[2] == slug:
                    raise ValueError('This slug already exists in the week; no files were changed.')
    if (notes / 'README.md').is_file():
        index = (notes / 'README.md').read_text(encoding='utf-8')
    else:
        index = f"""# 第 {week:02d} 周 · {span}

[全部周次](../../README.md)

<!-- chapters:start -->
| 编号 | 章节 | 原始记录 | 整理笔记 |
|---|---|---|---|
<!-- chapters:end -->
"""
    if index.count('<!-- chapters:end -->') != 1:
        raise ValueError('Chapter index marker missing or duplicated.')
    folder_number = max(numbers, default=0) + 1
    # Reserve IDs already assigned, even if a chapter directory was renamed.
    for note in ROOT.glob('week-*/2、整理笔记/*/note.md'):
        match = re.search(r'^id: W' + f'{week:02d}' + r'-C(\d+)$', note.read_text(encoding='utf-8'), re.M)
        if match:
            numbers.append(int(match[1]))
    number = max(numbers, default=0) + 1
    chapter_id = f'W{week:02d}-C{number:02d}'
    folder_name = f'{folder_number:02d}-{slug}'
    chapter = notes / folder_name
    original = originals / folder_name
    if chapter.exists() or original.exists():
        raise ValueError('Destination already exists; no files were changed.')
    date = dt.datetime.now(dt.timezone(dt.timedelta(hours=8))).date().isoformat()
    raw = render((TEMPLATES / 'chapter-raw.md').read_text(encoding='utf-8'), chapter_id, title, date)
    note = render((TEMPLATES / 'chapter-note.md').read_text(encoding='utf-8'), chapter_id, title, date)
    note = note.replace('{{source}}', f'../../1、自己笔记/{folder_name}/raw.md')
    display_title = title.replace('|', '\\|').replace('\t', ' ')
    label = f'{folder_number:02d}' if '| 顺序 |' in index else chapter_id
    extra = ' 待对照 |' if '| 对照 |' in index else ''
    row = (f'| {label} | {display_title} | [写原始笔记](../1、自己笔记/{folder_name}/raw.md) | '
           f'[看整理笔记]({folder_name}/note.md) |{extra}\n')
    index = index.replace('<!-- chapters:end -->', row + '<!-- chapters:end -->')
    for name in ('1、自己笔记', '2、整理笔记', '3、练习代码', '4、完整代码'):
        (week_dir / name).mkdir(parents=True, exist_ok=True)
    chapter.mkdir(parents=True, exist_ok=False)
    original.mkdir(parents=True, exist_ok=False)
    for path, content in [(original / 'raw.md', raw), (chapter / 'note.md', note)]:
        with path.open('x', encoding='utf-8', newline='\n') as output:
            output.write(content)
    (notes / 'README.md').write_text(index, encoding='utf-8', newline='\n')
    link = f'[{span}]({week_name}/2、整理笔记/README.md)'
    placeholder = f'| {week:02d} | {span} |'
    if link not in root_index:
        if placeholder in root_index:
            root_index = root_index.replace(placeholder, f'| {week:02d} | {link} |', 1)
        else:
            row = f'| {week:02d} | {link} | {display_title} | 待确定 |\n'
            root_index = root_index.replace('<!-- weeks:end -->', row + '<!-- weeks:end -->')
        root_index_path.write_text(root_index, encoding='utf-8', newline='\n')
    return chapter


def main() -> int:
    parser = argparse.ArgumentParser(description=__doc__)
    parser.add_argument('--week', type=int, required=True)
    parser.add_argument('--slug', required=True)
    parser.add_argument('--title', required=True)
    args = parser.parse_args()
    try:
        path = create_chapter(args.week, args.slug, args.title)
    except (ValueError, OSError) as exc:
        print(f'ERROR: {exc}', file=sys.stderr)
        return 1
    print('Created ' + str(path.relative_to(ROOT)))
    return 0


if __name__ == '__main__':
    sys.exit(main())
