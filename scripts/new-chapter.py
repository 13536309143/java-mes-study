"""Create a chapter from templates and update indexes; never overwrite notes."""
from __future__ import annotations

import argparse
import datetime as dt
import json
from pathlib import Path
import re
import sys

ROOT = Path(__file__).resolve().parent.parent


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
    week_name = f'week-{week:02d}'
    week_dir = ROOT / week_name
    notes = week_dir / 'notes'
    progress_path = ROOT / 'docs/progress.md'
    progress = progress_path.read_text(encoding='utf-8')
    if not week_dir.exists() and progress.count('<!-- progress:end -->') != 1:
        raise ValueError('Progress index marker missing or duplicated.')
    root_index_path = ROOT / 'README.md'
    root_index = root_index_path.read_text(encoding='utf-8')
    if root_index.count('<!-- weeks:end -->') != 1:
        raise ValueError('Global week index marker missing or duplicated.')
    numbers = []
    if week_dir.exists():
        if not all((week_dir / name).is_file() for name in ('README.md', 'plan.md', 'review.md', 'code/README.md')):
            raise ValueError('Existing week is incomplete; repair it before adding a chapter.')
        for folder in notes.iterdir():
            match = re.fullmatch(r'(\d{2,})-(.+)', folder.name)
            if folder.is_dir() and match:
                numbers.append(int(match[1]))
                if match[2] == slug:
                    raise ValueError('This slug already exists in the week; no files were changed.')
        index = (week_dir / 'README.md').read_text(encoding='utf-8')
    else:
        index = f'''# 第 {week:02d} 周：延伸学习

[全部周次](../README.md) · [本周计划](plan.md) · [本周代码](code/README.md) · [本周复盘](review.md) · [总进度](../docs/progress.md)

<!-- chapters:start -->
| 编号 | 章节 | 原始记录 | 规范笔记 |
|---|---|---|---|
<!-- chapters:end -->
'''
    if index.count('<!-- chapters:end -->') != 1:
        raise ValueError('Chapter index marker missing or duplicated.')
    folder_number = max(numbers, default=0) + 1
    # Reserve IDs already assigned, even if a chapter directory was renamed.
    for note in ROOT.glob('week-*/notes/*/note.md'):
        match = re.search(r'^id: W' + f'{week:02d}' + r'-C(\d+)$', note.read_text(encoding='utf-8'), re.M)
        if match:
            numbers.append(int(match[1]))
    number = max(numbers, default=0) + 1
    chapter_id = f'W{week:02d}-C{number:02d}'
    folder_name = f'{folder_number:02d}-{slug}'
    chapter = notes / folder_name
    if chapter.exists():
        raise ValueError('Destination already exists; no files were changed.')
    date = dt.datetime.now(dt.timezone(dt.timedelta(hours=8))).date().isoformat()
    raw = render((ROOT / 'templates/chapter-raw.md').read_text(encoding='utf-8'), chapter_id, title, date)
    note = render((ROOT / 'templates/chapter-note.md').read_text(encoding='utf-8'), chapter_id, title, date)
    review = (ROOT / 'templates/weekly-review.md').read_text(encoding='utf-8').replace('第 X 周', f'第 {week} 周')
    display_title = title.replace('|', '\\|').replace('\t', ' ')
    label = f'{folder_number:02d}' if '| 顺序 |' in index else chapter_id
    row = f'| {label} | {display_title} | [写原始笔记](notes/{folder_name}/raw.md) | [看整理笔记](notes/{folder_name}/note.md) |\n'
    index = index.replace('<!-- chapters:end -->', row + '<!-- chapters:end -->')
    is_new_week = not week_dir.exists()
    chapter.mkdir(parents=True, exist_ok=False)
    for name, content in [('raw.md', raw), ('note.md', note)]:
        with (chapter / name).open('x', encoding='utf-8', newline='\n') as output:
            output.write(content)
    if is_new_week:
        code = week_dir / 'code'
        (code / 'src').mkdir(parents=True)
        (code / 'src/.gitkeep').touch()
        (code / 'README.md').write_text(
            f'# 第 {week:02d} 周代码\n\n[本周笔记](../README.md) · [周计划](../plan.md) · [复盘](../review.md)\n\n'
            '本周独立练习放在 `src/`，补充示例放在 `supplements/`。记录运行命令、预期和实际结果。\n',
            encoding='utf-8', newline='\n')
        if f'(../{week_name}/README.md)' not in progress:
            entry = f'| [ ] | [第 {week:02d} 周：延伸学习](../{week_name}/README.md) | 待记录 | [复盘](../{week_name}/review.md) · 待验收 |\n'
            progress_path.write_text(progress.replace('<!-- progress:end -->', entry + '<!-- progress:end -->'),
                                     encoding='utf-8', newline='\n')
        (week_dir / 'plan.md').write_text(f'''# 第 {week:02d} 周计划

## 本周目标

待本人确定。

## 章节与任务

按本周章节选择一到三个主要任务，自行安排时间，不细排到每天。

## 时间预算

计划时长待填写；按实际情况调整。

## 验收标准

- [ ] 能解释核心概念。
- [ ] 能独立完成练习，并保留实际验证证据。

[本周目录](README.md) · [本周复盘](review.md)
''', encoding='utf-8', newline='\n')
        (week_dir / 'review.md').write_text(review, encoding='utf-8', newline='\n')
    (week_dir / 'README.md').write_text(index, encoding='utf-8', newline='\n')
    if f'({week_name}/README.md)' not in root_index:
        row = (f'| {week:02d} | [延伸学习]({week_name}/README.md) | {display_title} | '
               f'[计划]({week_name}/plan.md) · [代码]({week_name}/code/README.md) · [复盘]({week_name}/review.md) | 待记录 |\n')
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
