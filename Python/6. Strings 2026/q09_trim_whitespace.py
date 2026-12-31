"""9. Trim Whitespaces using strip()."""


def main() -> None:
    raw = "   JALA Academy   "
    print(f"Original: {raw!r}")
    print(f"Stripped: {raw.strip()!r}")


if __name__ == "__main__":
    main()
