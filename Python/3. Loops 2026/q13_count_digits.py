"""13. Count the number of digits in a given number using a loop."""


def count_digits(num: int) -> int:
    if num == 0:
        return 1
    num = abs(num)
    count = 0
    while num > 0:
        num //= 10
        count += 1
    return count


def main() -> None:
    num = int(input("Enter an integer: "))
    print(f"Number of digits in {num}: {count_digits(num)}")


if __name__ == "__main__":
    main()
