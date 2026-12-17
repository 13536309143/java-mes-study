"""Start one personal chapter without creating extra study-note files."""
from __future__ import annotations

import argparse
import datetime as dt
import json
from pathlib import Path
import re
import sys

ROOT = Path(__file__).resolve().parents[3]


def period(number: int) -> str:
    monday = dt.date(2026, 12, 7) + dt.timedelta(weeks=number - 1)
    return '-'.join(f'{d.year}.{d.month}.{d.day}' for d in (monday, monday + dt.timedelta(days=6)))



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
    originals = week_dir / '1-personal-notes'
    root_path = ROOT / 'README.md'
    index = root_path.read_text(encoding='utf-8')
    if index.count('<!-- weeks:end -->') != 1:
        raise ValueError('Unexpected week index.')
    numbers = []
    for directory in originals.glob('*'):
        match = re.fullmatch(r'(\d{2,})-(.+)', directory.name)
        if match:
            numbers.append(int(match[1]))
            if match[2] == slug:
                raise ValueError('Duplicate chapter.')
    order = max(numbers, default=0) + 1
    for file in originals.glob('*/raw.md'):
        match = re.search(r'^id: W\d+-C(\d+)-RAW$', file.read_text(encoding='utf-8-sig'), re.M)
        if match:
            numbers.append(int(match[1]))
    number = max(numbers, default=0) + 1
    raw = originals / f'{order:02d}-{slug}' / 'raw.md'
    if raw.exists():
        raise ValueError('Existing file.')
    for name in ['1-personal-notes', '2-study-notes', '3-practice-code', '4-complete-code']:
        folder = week_dir / name
        folder.mkdir(parents=True, exist_ok=True)
        if name != '1-personal-notes' and not any(folder.iterdir()):
            (folder / '.gitkeep').touch(exist_ok=False)
    raw.parent.mkdir(exist_ok=False)
    with raw.open('x', encoding='utf-8', newline='\n') as stream:
        stream.write(f'---\nid: W{week:02d}-C{number:02d}-RAW\ntitle: {json.dumps(title, ensure_ascii=False)}\n'
                     f'status: 待记录\n---\n\n# {title}\n\n{span}\n')
    if week_name not in index:
        row = f'| {week:02d} | [{span}]({week_name}/) | 延伸学习 | 待确定 |\n'
        root_path.write_text(index.replace('<!-- weeks:end -->', row + '<!-- weeks:end -->'),
                             encoding='utf-8', newline='\n')
    return raw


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
