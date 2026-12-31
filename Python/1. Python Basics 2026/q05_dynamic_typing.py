"""5. Type Checking & Dynamic Typing: Reassign different types to the same variable."""


def main() -> None:
    data = 42
    print(f"Value: {data!r}, Type: {type(data)}")

    data = 3.14
    print(f"Value: {data!r}, Type: {type(data)}")

    data = "Python"
    print(f"Value: {data!r}, Type: {type(data)}")

    data = True
    print(f"Value: {data!r}, Type: {type(data)}")

    data = [1, 2, 3]
    print(f"Value: {data!r}, Type: {type(data)}")


if __name__ == "__main__":
    main()
