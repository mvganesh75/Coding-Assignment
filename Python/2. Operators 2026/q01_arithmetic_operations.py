"""1. Basic Arithmetic Operations: +, -, *, / on two numbers."""


def arithmetic_operations(a: float, b: float) -> None:
    print(f"{a} + {b} = {a + b}")
    print(f"{a} - {b} = {a - b}")
    print(f"{a} * {b} = {a * b}")
    if b != 0:
        print(f"{a} / {b} = {a / b}")
    else:
        print("Division by zero is undefined.")


def main() -> None:
    a = float(input("Enter first number: "))
    b = float(input("Enter second number: "))
    arithmetic_operations(a, b)


if __name__ == "__main__":
    main()
