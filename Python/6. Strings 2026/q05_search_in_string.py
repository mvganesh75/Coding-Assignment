"""5. Search in String using find() and index() with error handling."""


def main() -> None:
    text = "Welcome to JALA Academy"

    pos_find = text.find("JALA")
    print("find('JALA'):", pos_find)
    print("find('Missing'):", text.find("Missing"))  # Returns -1 when not found

    try:
        pos_index = text.index("Academy")
        print("index('Academy'):", pos_index)
        text.index("Missing")
    except ValueError as err:
        print("index('Missing') raised ValueError:", err)


if __name__ == "__main__":
    main()
