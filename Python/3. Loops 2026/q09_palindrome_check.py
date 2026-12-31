"""9. Check whether a number is a palindrome or not."""


def is_palindrome(num: int) -> bool:
    if num < 0:
        return False
    original = num
    reversed_num = 0
    while num > 0:
        reversed_num = reversed_num * 10 + (num % 10)
        num //= 10
    return original == reversed_num


def main() -> None:
    num = int(input("Enter an integer: "))
    if is_palindrome(num):
        print(f"{num} is a palindrome.")
    else:
        print(f"{num} is not a palindrome.")


if __name__ == "__main__":
    main()
