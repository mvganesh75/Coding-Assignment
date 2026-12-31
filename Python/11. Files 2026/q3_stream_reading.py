"""
Assignment 11 - Question 3: Read File Using File Object (Stream)
Compares read(), readline(), and readlines() outputs.
"""

from pathlib import Path

SAMPLE_FILE = Path(__file__).parent / "sample.txt"


def ensure_sample_file() -> None:
    if not SAMPLE_FILE.exists():
        SAMPLE_FILE.write_text(
            "Line 1: Welcome to Python File Handling.\n"
            "Line 2: Comparing read, readline, readlines.\n"
            "Line 3: Final line.\n",
            encoding="utf-8",
        )


def compare_read_methods(file_path: Path) -> None:
    with open(file_path, "r", encoding="utf-8") as f:
        print("1) Using read() -> returns a single string:")
        print(repr(f.read()))

    with open(file_path, "r", encoding="utf-8") as f:
        print("\n2) Using readline() -> returns one line at a time:")
        print("First call :", repr(f.readline()))
        print("Second call:", repr(f.readline()))

    with open(file_path, "r", encoding="utf-8") as f:
        print("\n3) Using readlines() -> returns a list of all lines:")
        print(f.readlines())


if __name__ == "__main__":
    ensure_sample_file()
    compare_read_methods(SAMPLE_FILE)
