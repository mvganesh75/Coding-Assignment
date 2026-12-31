"""4. Print all even and odd numbers from 1 to 50, clearly labeled."""


def main() -> None:
    for num in range(1, 51):
        label = "Even" if num % 2 == 0 else "Odd"
        print(f"{num}: {label}")


if __name__ == "__main__":
    main()
