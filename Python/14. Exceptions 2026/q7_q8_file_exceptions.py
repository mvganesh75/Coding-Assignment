"""
Assignment 14 - Questions 7 & 8: Using finally & FileNotFoundError
- Q7: Opens a file with try-except-finally and ensures the file is closed properly.
- Q8: Attempts to open a non-existent file and handles FileNotFoundError.
"""

from pathlib import Path

BASE_DIR = Path(__file__).parent


def open_with_finally(file_path: Path) -> None:
    file_obj = None
    try:
        file_obj = open(file_path, "r", encoding="utf-8")
        print("Q7 File content:", file_obj.read())
    except FileNotFoundError:
        print(f"Q8 FileNotFoundError: '{file_path.name}' does not exist.")
    finally:
        if file_obj is not None and not file_obj.closed:
            file_obj.close()
            print("Q7 finally block: file closed properly.")
        else:
            print("Q7 finally block: cleanup check complete.")


if __name__ == "__main__":
    sample_path = BASE_DIR / "sample_existing.txt"
    sample_path.write_text("Hello from try-except-finally demo!", encoding="utf-8")

    print("--- Testing existing file (Q7) ---")
    open_with_finally(sample_path)

    print("\n--- Testing missing file (Q8) ---")
    open_with_finally(BASE_DIR / "does_not_exist.txt")
