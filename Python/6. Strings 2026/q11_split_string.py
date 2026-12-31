"""11. Split a String into a list using split()."""


def main() -> None:
    csv_line = "Python,Java,C++,JavaScript"
    parts = csv_line.split(",")
    print("Original:", csv_line)
    print("Split list:", parts)


if __name__ == "__main__":
    main()
