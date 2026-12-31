"""
Assignment 11 - Question 7: Count Words, Lines, and Characters
"""

from pathlib import Path

SAMPLE_FILE = Path(__file__).parent / "sample.txt"


def count_file_stats(file_path: Path) -> tuple[int, int, int]:
    if not file_path.exists():
        file_path.write_text(
            "Python is powerful.\nFile handling is easy.\n", encoding="utf-8"
        )

    with open(file_path, "r", encoding="utf-8") as file:
        lines = file.readlines()

    num_lines = len(lines)
    num_words = sum(len(line.split()) for line in lines)
    num_chars = sum(len(line) for line in lines)
    return num_lines, num_words, num_chars


if __name__ == "__main__":
    lines, words, chars = count_file_stats(SAMPLE_FILE)
    print(f"Lines     : {lines}")
    print(f"Words     : {words}")
    print(f"Characters: {chars}")
