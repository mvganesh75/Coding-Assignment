"""10. Check whether a number is even or odd using conditional statements."""


def main() -> None:
    num = int(input("Enter an integer: "))
    if num % 2 == 0:
        print(f"{num} is Even.")
    else:
        print(f"{num} is Odd.")


if __name__ == "__main__":
    main()
