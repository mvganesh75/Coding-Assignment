"""
Assignment 11 - Question 1: Read a Text File
Opens a .txt file in 'r' mode, reads its contents, and prints them to the console.
"""

from pathlib import Path

BASE_DIR = Path(__file__).parent
SAMPLE_FILE = BASE_DIR / "sample.txt"


def ensure_sample_file() -> None:
    if not SAMPLE_FILE.exists():
        SAMPLE_FILE.write_text(
            "Line 1: Welcome to Python File Handling.\n"
            "Line 2: Reading files with mode 'r'.\n"
            "Line 3: End of sample file.\n",
            encoding="utf-8",
        )


def read_text_file(file_path: Path) -> None:
    with open(file_path, "r", encoding="utf-8") as file:
        content = file.read()
        print("File Contents:\n" + content)


if __name__ == "__main__":
    ensure_sample_file()
    read_text_file(SAMPLE_FILE)
