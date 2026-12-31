"""
Assignment 14 - Questions 9, 10, 11, 12: TypeError, AttributeError, IndexError, else Block
"""


def demo_type_error() -> None:
    try:
        result = "Age: " + 25  # type: ignore[operator]
        print(result)
    except TypeError as exc:
        print(f"Q9 Caught TypeError: {exc}")


def demo_attribute_error() -> None:
    try:
        num = 42
        num.append(10)  # type: ignore[attr-defined]
    except AttributeError as exc:
        print(f"Q10 Caught AttributeError: {exc}")


def demo_index_error() -> None:
    items = [10, 20, 30]
    try:
        print(items[5])
    except IndexError as exc:
        print(f"Q11 Caught IndexError: {exc}")


def demo_else_block(x: int, y: int) -> None:
    try:
        quotient = x / y
    except ZeroDivisionError:
        print("Q12 Error: Division by zero.")
    else:
        print(f"Q12 else block executed (no exception): {x} / {y} = {quotient}")


if __name__ == "__main__":
    demo_type_error()
    demo_attribute_error()
    demo_index_error()
    demo_else_block(20, 4)
    demo_else_block(20, 0)
