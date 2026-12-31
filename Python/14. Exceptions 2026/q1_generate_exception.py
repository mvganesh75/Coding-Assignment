"""
Assignment 14 - Question 1: Generate an Exception
Causes a runtime error (ZeroDivisionError) without exception handling.
"""


def cause_division_by_zero() -> None:
    numerator = 10
    denominator = 0
    # Deliberately unhandled runtime error:
    result = numerator / denominator
    print(result)


if __name__ == "__main__":
    cause_division_by_zero()
