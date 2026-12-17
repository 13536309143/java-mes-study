"""Prepare dated weekly folders and Git placeholders without creating personal notes."""
from __future__ import annotations

import argparse
import datetime as dt
from pathlib import Path
import sys

ROOT = Path(__file__).resolve().parents[3]


def period(number: int) -> str:
    monday = dt.date(2026, 12, 7) + dt.timedelta(weeks=number - 1)
    return '-'.join(f'{d.year}.{d.month}.{d.day}' for d in (monday, monday + dt.timedelta(days=6)))


def prepare_week(week: int) -> Path:
    if not 1 <= week <= 9999:
        raise ValueError('Week must be 1..9999.')
    span = period(week)
    week_name = f'week-{week:02d}_{span}'
    if any(p.name != week_name for p in ROOT.glob(f'week-{week:02d}_*')):
        raise ValueError('Existing week has conflicting dates.')
    week_dir = ROOT / week_name
    root_path = ROOT / 'README.md'
    index = root_path.read_text(encoding='utf-8')
    if index.count('<!-- weeks:end -->') != 1:
        raise ValueError('Unexpected week index.')
    for name in ['1-personal-notes', '2-study-notes', '3-practice-code', '4-complete-code']:
        folder = week_dir / name
        folder.mkdir(parents=True, exist_ok=True)
        if not any(folder.iterdir()):
            (folder / '.gitkeep').touch(exist_ok=False)
    if week_name not in index:
        row = f'| {week:02d} | [{span}]({week_name}/) | 延伸学习 | 待确定 |\n'
        root_path.write_text(index.replace('<!-- weeks:end -->', row + '<!-- weeks:end -->'),
                             encoding='utf-8', newline='\n')
    return week_dir


def main() -> int:
    parser = argparse.ArgumentParser(description=__doc__)
    parser.add_argument('--week', type=int, required=True)
    args = parser.parse_args()
    try:
        path = prepare_week(args.week)
    except (ValueError, OSError) as exc:
        print(f'ERROR: {exc}', file=sys.stderr)
        return 1
    print('Ready: ' + str(path.relative_to(ROOT)))
    return 0


if __name__ == '__main__':
    sys.exit(main())
