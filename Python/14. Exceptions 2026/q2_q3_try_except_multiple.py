"""
Assignment 14 - Questions 2 & 3: Handle Exception & Multiple Except Blocks
- Q2: Handle ZeroDivisionError gracefully with try-except.
- Q3: Take user input and handle ZeroDivisionError and ValueError separately.
"""


def safe_divide_fixed() -> None:
    try:
        result = 10 / 0
        print("Result:", result)
    except ZeroDivisionError as exc:
        print(f"Q2 Handled error gracefully: {exc}")


def safe_divide_user_input() -> None:
    try:
        a = int(input("Enter numerator (integer): "))
        b = int(input("Enter denominator (integer): "))
        result = a / b
        print(f"Q3 Result: {result}")
    except ZeroDivisionError:
        print("Q3 Error: Cannot divide by zero.")
    except ValueError:
        print("Q3 Error: Invalid input. Please enter valid integers.")


if __name__ == "__main__":
    safe_divide_fixed()
    safe_divide_user_input()
