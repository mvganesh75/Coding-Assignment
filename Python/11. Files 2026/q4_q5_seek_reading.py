"""
Assignment 11 - Questions 4 & 5: Random Access & Specific Index Reading
- Q4: Move cursor to a specific position using seek() and read from there.
- Q5: Jump to a given index using seek() and read a fixed number of characters.
"""

from pathlib import Path

SAMPLE_FILE = Path(__file__).parent / "sample.txt"


def ensure_sample_file() -> None:
    if not SAMPLE_FILE.exists():
        SAMPLE_FILE.write_text(
            "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ\nSecond line of text.",
            encoding="utf-8",
        )


def random_access_demo(file_path: Path) -> None:
    with open(file_path, "r", encoding="utf-8") as file:
        # Q4: Move cursor to byte offset 10 and read until the end
        file.seek(10)
        print("Q4 - Reading from position 10 to end:")
        print(file.read())

        # Q5: Jump to index 5 and read exactly 8 characters
        file.seek(5)
        chunk = file.read(8)
        print("\nQ5 - Reading 8 characters starting from index 5:")
        print(repr(chunk))


if __name__ == "__main__":
    ensure_sample_file()
    random_access_demo(SAMPLE_FILE)
