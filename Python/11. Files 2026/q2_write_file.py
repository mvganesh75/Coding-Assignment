"""
Assignment 11 - Question 2: Write to a Text File
Takes input from the user and writes/appends it to a .txt file using 'w' and 'a' modes.
"""

from pathlib import Path

OUTPUT_FILE = Path(__file__).parent / "user_output.txt"


def write_and_append_file() -> None:
    first_line = input("Enter text to write to the file (mode 'w'): ")
    with open(OUTPUT_FILE, "w", encoding="utf-8") as file:
        file.write(first_line + "\n")

    second_line = input("Enter text to append to the file (mode 'a'): ")
    with open(OUTPUT_FILE, "a", encoding="utf-8") as file:
        file.write(second_line + "\n")

    print("\nUpdated file contents:")
    with open(OUTPUT_FILE, "r", encoding="utf-8") as file:
        print(file.read())


if __name__ == "__main__":
    write_and_append_file()
