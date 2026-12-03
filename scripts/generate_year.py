"""
generate advent of code directory structures.

usage:
    python scripts/generate_year.py --year 2026 --days 12

arguments:
    --year: advent of code year
    --days: number of day directories to generate

creates a year directory in the repository root, with a directory
for each day containing solution.java and input.txt.
"""

import argparse
from pathlib import Path

# assumes this script lives in <repo-root>/scripts/
REPO_ROOT = Path(__file__).resolve().parent.parent

def positive_int(value):
    """validate that a cli argument is a positive integer."""
    try:
        number = int(value)
    except ValueError:
        raise argparse.ArgumentTypeError("must be an integer.")

    if number <= 0:
        raise argparse.ArgumentTypeError("must be greater than zero.")

    return number

def create_file(path, content=""):
    """create a file without overwriting an existing one."""
    try:
        with path.open("x", encoding="utf-8") as file:
            file.write(content)
        print(f"  created: {path.name}")
    except FileExistsError:
        print(f"  skipped: {path.name} (already exists)")

def generate_year(year, days):
    """generate the directory structure for an advent of code year."""

    year_dir = REPO_ROOT / str(year)
    year_dir.mkdir(parents=True, exist_ok=True)

    print(f"\ngenerating advent of code {year}...\n")

    for day in range(1, days + 1):
        day_dir = year_dir / f"day-{day:02d}"
        day_dir.mkdir(parents=True, exist_ok=True)

        print(f"day {day:02d}:")

        create_file(
            day_dir / "solution.java",
            f"// advent of code {year}: day {day:02d}\n\n"
            "class Solution {\n"
            "    public static void main(string[] args) {\n"
            "        // todo: implement solution\n"
            "    }\n"
            "}\n"
        )

        create_file(day_dir / "input.txt")

    print(f"\nsuccessfully generated {days} day(s) for {year}!")
    print(f"location: {year_dir}")

def main():
    parser = argparse.ArgumentParser(
        description="generate an advent of code year directory structure."
    )

    parser.add_argument(
        "--year",
        type=positive_int,
        required=True,
        help="advent of code year (e.g. 2026)"
    )

    parser.add_argument(
        "--days",
        type=positive_int,
        required=True,
        help="number of days to generate (e.g. 12)"
    )

    args = parser.parse_args()

    generate_year(args.year, args.days)

if __name__ == "__main__":
    main()
