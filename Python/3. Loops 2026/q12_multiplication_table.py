"""12. Multiplication Table Generator."""


def main() -> None:
    num = int(input("Enter a number for its multiplication table: "))
    for i in range(1, 11):
        print(f"{num} x {i} = {num * i}")


if __name__ == "__main__":
    main()
