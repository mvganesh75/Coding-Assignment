"""7. Check whether a number is an Armstrong number or not."""


def is_armstrong(num: int) -> bool:
    if num < 0:
        return False
    digits = str(num)
    power = len(digits)
    return sum(int(d) ** power for d in digits) == num


def main() -> None:
    num = int(input("Enter a non-negative integer: "))
    if is_armstrong(num):
        print(f"{num} is an Armstrong number.")
    else:
        print(f"{num} is not an Armstrong number.")


if __name__ == "__main__":
    main()
