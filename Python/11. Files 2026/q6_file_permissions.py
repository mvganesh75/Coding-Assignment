"""
Assignment 11 - Question 6: Check File Permissions
Uses os.access() with os.R_OK and os.W_OK to check read and write permissions.
"""

import os
from pathlib import Path

TARGET_FILE = Path(__file__).parent / "sample.txt"


def check_permissions(file_path: Path) -> None:
    if not file_path.exists():
        file_path.write_text("Permission check sample file.\n", encoding="utf-8")

    can_read = os.access(file_path, os.R_OK)
    can_write = os.access(file_path, os.W_OK)

    print(f"Checking permissions for: {file_path.name}")
    print(f"Read permission  (os.R_OK): {can_read}")
    print(f"Write permission (os.W_OK): {can_write}")


if __name__ == "__main__":
    check_permissions(TARGET_FILE)
