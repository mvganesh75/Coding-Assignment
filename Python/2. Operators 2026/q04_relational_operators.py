"""4. Relational Operators Demonstration: <, <=, >, >=."""


def main() -> None:
    a = float(input("Enter first number: "))
    b = float(input("Enter second number: "))

    print(f"{a} < {b}  -> {a < b}")
    print(f"{a} <= {b} -> {a <= b}")
    print(f"{a} > {b}  -> {a > b}")
    print(f"{a} >= {b} -> {a >= b}")


if __name__ == "__main__":
    main()
