"""7. Operator-Based Calculator: +, -, *, /."""


def calculate(a: float, b: float, operator: str) -> float | None:
    if operator == "+":
        return a + b
    if operator == "-":
        return a - b
    if operator == "*":
        return a * b
    if operator == "/":
        if b == 0:
            print("Error: Division by zero.")
            return None
        return a / b
    print(f"Error: Unsupported operator '{operator}'.")
    return None


def main() -> None:
    a = float(input("Enter first number: "))
    b = float(input("Enter second number: "))
    op = input("Enter operator (+, -, *, /): ").strip()

    result = calculate(a, b, op)
    if result is not None:
        print(f"{a} {op} {b} = {result}")


if __name__ == "__main__":
    main()
