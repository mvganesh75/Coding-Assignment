"""6. Compare Strings using == and !=."""


def main() -> None:
    s1 = "Python"
    s2 = "Python"
    s3 = "Java"

    print(f"{s1!r} == {s2!r}: {s1 == s2}")
    print(f"{s1!r} != {s3!r}: {s1 != s3}")


if __name__ == "__main__":
    main()
