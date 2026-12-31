"""5. Find Smaller and Larger Numbers."""


def main() -> None:
    a = float(input("Enter first number: "))
    b = float(input("Enter second number: "))

    if a < b:
        print(f"Smaller: {a}, Larger: {b}")
    elif b < a:
        print(f"Smaller: {b}, Larger: {a}")
    else:
        print(f"Both numbers are equal: {a}")


if __name__ == "__main__":
    main()
