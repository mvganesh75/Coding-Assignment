"""
Assignment 14 - Questions 4 & 5: Raise an Exception Manually
- Q4: Function accepting age that raises ValueError if age < 18.
- Q5: Function that always raises an exception; demonstrated both unhandled (in helper)
      and properly handled with try-except.
"""


# Q4: Raise exception with custom message
def verify_age(age: int) -> str:
    if age < 18:
        raise ValueError(f"Access denied: age {age} is below 18.")
    return "Access granted: eligible."


# Q5: Function that always raises an exception
def always_fails() -> None:
    raise RuntimeError("This function always raises an exception.")


if __name__ == "__main__":
    # Q4 demonstration
    for test_age in (21, 15):
        try:
            print(verify_age(test_age))
        except ValueError as exc:
            print(f"Q4 Caught exception: {exc}")

    # Q5 demonstration (handled properly; calling always_fails() without try-except crashes the program)
    try:
        always_fails()
    except RuntimeError as exc:
        print(f"Q5 Handled always_fails(): {exc}")
