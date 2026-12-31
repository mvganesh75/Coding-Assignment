"""12. Convert Integer to String using str()."""


def main() -> None:
    number = 2026
    text_number = str(number)
    print(f"Value: {text_number!r}, Type: {type(text_number).__name__}")


if __name__ == "__main__":
    main()
