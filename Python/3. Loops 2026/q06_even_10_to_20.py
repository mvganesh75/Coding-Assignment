"""6. Print all even numbers between 10 and 20 using a while loop."""


def main() -> None:
    num = 10
    while num <= 20:
        if num % 2 == 0:
            print(num)
        num += 1


if __name__ == "__main__":
    main()
