"""3. Equal and Not Equal Check using == and != operators."""


def main() -> None:
    a = int(input("Enter first number: "))
    b = int(input("Enter second number: "))

    if a == b:
        print(f"{a} == {b}: Numbers are equal.")
    if a != b:
        print(f"{a} != {b}: Numbers are not equal.")


if __name__ == "__main__":
    main()
