"""2. Simulating Increment and Decrement using += 1 and -= 1."""


def increment_and_decrement(num: int) -> None:
    print("Initial value:", num)
    num += 1
    print("After increment (+= 1):", num)
    num -= 1
    print("After decrement (-= 1):", num)


def main() -> None:
    num = int(input("Enter an integer: "))
    increment_and_decrement(num)


if __name__ == "__main__":
    main()
