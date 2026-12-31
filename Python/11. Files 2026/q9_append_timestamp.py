"""
Assignment 11 - Question 9: Append Data with Timestamp
Appends data to a file along with the current date and time.
"""

from datetime import datetime
from pathlib import Path

LOG_FILE = Path(__file__).parent / "activity_log.txt"


def append_with_timestamp(message: str) -> None:
    timestamp = datetime.now().strftime("%Y-%m-%d %H:%M:%S")
    entry = f"[{timestamp}] {message}\n"

    with open(LOG_FILE, "a", encoding="utf-8") as file:
        file.write(entry)

    print(f"Appended: {entry.strip()}")


if __name__ == "__main__":
    append_with_timestamp("Program executed successfully.")
