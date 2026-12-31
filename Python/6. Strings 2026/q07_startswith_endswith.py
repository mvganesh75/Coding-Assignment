"""7. Check prefix and suffix using startswith() and endswith()."""


def main() -> None:
    text = "python_basics_2026.py"
    print("Text:", text)
    print("Starts with 'python'?:", text.startswith("python"))
    print("Ends with '.py'?:", text.endswith(".py"))


if __name__ == "__main__":
    main()
