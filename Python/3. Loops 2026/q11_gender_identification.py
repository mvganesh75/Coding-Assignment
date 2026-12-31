"""11. Gender Identification: 'M' -> Male, 'F' -> Female, else Invalid Input."""


def main() -> None:
    gender = input("Enter gender (M/F): ").strip().upper()
    if gender == "M":
        print("Male")
    elif gender == "F":
        print("Female")
    else:
        print("Invalid Input")


if __name__ == "__main__":
    main()
