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
    progress_path = RESOURCES / 'progress.md'
    progress = progress_path.read_text(encoding='utf-8')
    if not week_dir.exists() and progress.count('<!-- progress:end -->') != 1:
        raise ValueError('Progress index marker missing or duplicated.')
    root_index_path = ROOT / 'README.md'
    root_index = root_index_path.read_text(encoding='utf-8')
    if root_index.count('<!-- weeks:end -->') != 1:
        raise ValueError('Global week index marker missing or duplicated.')
    numbers = []
    if week_dir.exists():
        if not all((week_dir / name).is_file() for name in ('2、整理笔记/README.md', '2、整理笔记/plan.md', '1、自己笔记/review.md',
                                                          '3、练习代码/README.md', '4、完整代码/README.md')):
            raise ValueError('Existing week is incomplete; repair it before adding a chapter.')
        for folder in notes.iterdir():
            match = re.fullmatch(r'(\d{2,})-(.+)', folder.name)
            if folder.is_dir() and match:
                numbers.append(int(match[1]))
                if match[2] == slug:
                    raise ValueError('This slug already exists in the week; no files were changed.')
        index = (notes / 'README.md').read_text(encoding='utf-8')
    else:
        index = f'''# 第 {week:02d} 周 · 延伸学习\n\n**{span}**\n\n[全部周次](../../README.md) · [本周计划](plan.md) · [练习代码](../3、练习代码/README.md) · [完整代码](../4、完整代码/README.md) · [本周复盘](../1、自己笔记/review.md) · [总进度](../../week-01_2026.12.7-2026.12.13/2、整理笔记/学习资料/progress.md)

<!-- chapters:start -->
| 编号 | 章节 | 原始记录 | 规范笔记 |
|---|---|---|---|
<!-- chapters:end -->
'''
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
    review = (TEMPLATES / 'weekly-review.md').read_text(encoding='utf-8').replace('第 X 周', f'第 {week} 周')
    review = review.replace('\n', f'\n\n**{span}**\n', 1)
    display_title = title.replace('|', '\\|').replace('\t', ' ')
    label = f'{folder_number:02d}' if '| 顺序 |' in index else chapter_id
    extra = ' 待对照 |' if '| 对照 |' in index else ''
    row = (f'| {label} | {display_title} | [写原始笔记](../1、自己笔记/{folder_name}/raw.md) | '
           f'[看整理笔记]({folder_name}/note.md) |{extra}\n')
    index = index.replace('<!-- chapters:end -->', row + '<!-- chapters:end -->')
    is_new_week = not week_dir.exists()
    chapter.mkdir(parents=True, exist_ok=False)
    original.mkdir(parents=True, exist_ok=False)
    for path, content in [(original / 'raw.md', raw), (chapter / 'note.md', note)]:
        with path.open('x', encoding='utf-8', newline='\n') as output:
            output.write(content)
    if is_new_week:
        complete = week_dir / '4、完整代码'
        complete.mkdir()
        (complete / 'README.md').write_text(
            f'# 第 {week:02d} 周 · 完整代码　{span}\n\n[本周目录](../2、整理笔记/README.md) · [我的练习](../3、练习代码/README.md)\n\n'
            '暂无参考实现。按知识点保存源码、运行命令、输入样例与实际输出。\n', encoding='utf-8', newline='\n')
        code = week_dir / '3、练习代码'
        (code / 'src').mkdir(parents=True)
        (code / 'src/.gitkeep').touch()
        (code / 'README.md').write_text(
            f'# 第 {week:02d} 周代码　{span}\n\n[本周笔记](../2、整理笔记/README.md) · [周计划](../2、整理笔记/plan.md) · [复盘](../1、自己笔记/review.md)\n\n'
            '本周独立练习放在 `src/`，完整参考示例放在同周 `4、完整代码/`。记录运行命令、预期和实际结果。\n',
            encoding='utf-8', newline='\n')
        if f'(../../../{week_name}/2、整理笔记/README.md)' not in progress:
            entry = f'| [ ] | [{span} · 第 {week:02d} 周 延伸学习](../../../{week_name}/2、整理笔记/README.md) | 待记录 | [复盘](../../../{week_name}/1、自己笔记/review.md) · 待验收 |\n'
            progress_path.write_text(progress.replace('<!-- progress:end -->', entry + '<!-- progress:end -->'),
                                     encoding='utf-8', newline='\n')
        (notes / 'plan.md').write_text(f'''# 第 {week:02d} 周计划

**{span}**

## 本周目标

待本人确定。

## 章节与任务

按本周章节选择一到三个主要任务，自行安排时间，不细排到每天。

## 时间预算

计划时长待填写；按实际情况调整。

## 验收标准

- [ ] 能解释核心概念。
- [ ] 能独立完成练习，并保留实际验证证据。

[本周目录](README.md) · [本周复盘](../1、自己笔记/review.md)
''', encoding='utf-8', newline='\n')
        (originals / 'review.md').write_text(review, encoding='utf-8', newline='\n')
    (notes / 'README.md').write_text(index, encoding='utf-8', newline='\n')
    if f'({week_name}/2、整理笔记/README.md)' not in root_index:
        row = (f'| {week:02d} | [{span}]({week_name}/2、整理笔记/README.md) | {display_title} | 待确定 | '
               f'[计划]({week_name}/2、整理笔记/plan.md) · [复盘]({week_name}/1、自己笔记/review.md) |\n')
        root_index_path.write_text(root_index.replace('<!-- weeks:end -->', row + '<!-- weeks:end -->'), encoding='utf-8', newline='\n')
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
