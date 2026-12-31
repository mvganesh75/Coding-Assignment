"""
Assignment 11 - Question 8: Copy File Content
Copies content from a source file to a destination file.
"""

from pathlib import Path

BASE_DIR = Path(__file__).parent
SOURCE_FILE = BASE_DIR / "sample.txt"
DEST_FILE = BASE_DIR / "sample_copy.txt"


def copy_file_content(src: Path, dst: Path) -> None:
    if not src.exists():
        src.write_text("Default source content to copy.\n", encoding="utf-8")

    with open(src, "r", encoding="utf-8") as source_f:
        content = source_f.read()

    with open(dst, "w", encoding="utf-8") as dest_f:
        dest_f.write(content)

    print(f"Copied content from '{src.name}' to '{dst.name}'.")


if __name__ == "__main__":
    copy_file_content(SOURCE_FILE, DEST_FILE)
