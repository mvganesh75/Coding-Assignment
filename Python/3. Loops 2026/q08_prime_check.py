"""8. Check whether a number is prime or not."""


def is_prime(num: int) -> bool:
    if num <= 1:
        return False
    for divisor in range(2, int(num**0.5) + 1):
        if num % divisor == 0:
            return False
    return True


def main() -> None:
    num = int(input("Enter an integer: "))
    if is_prime(num):
        print(f"{num} is a prime number.")
    else:
        print(f"{num} is not a prime number.")


if __name__ == "__main__":
    main()
