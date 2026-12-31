"""
Assignment 14 - Question 14: Input Validation System
Keeps asking for user input until valid integer data within range is entered.
"""


def get_valid_age() -> int:
    while True:
        raw = input("Enter a valid age (1-120): ")
        try:
            age = int(raw)
            if not 1 <= age <= 120:
                raise ValueError("Age must be between 1 and 120.")
            return age
        except ValueError as exc:
            print(f"Invalid input ({exc}). Please try again.")


if __name__ == "__main__":
    valid_age = get_valid_age()
    print(f"Accepted valid age: {valid_age}")
