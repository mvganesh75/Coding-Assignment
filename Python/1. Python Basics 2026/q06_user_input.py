"""6. User Input Practice: Take user input for Name and Age."""


def main() -> None:
    name = input("Enter your name: ").strip()
    age = int(input("Enter your age: ").strip())
    print(f"Hello, {name}! You are {age} years old.")


if __name__ == "__main__":
    main()
