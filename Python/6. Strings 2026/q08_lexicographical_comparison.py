"""8. Lexicographical Comparison using < and >."""


def compare_lexicographically(s1: str, s2: str) -> None:
    if s1 < s2:
        print(f"{s1!r} comes before {s2!r} lexicographically.")
    elif s1 > s2:
        print(f"{s1!r} comes after {s2!r} lexicographically.")
    else:
        print(f"{s1!r} and {s2!r} are equal.")


if __name__ == "__main__":
    compare_lexicographically("apple", "banana")
    compare_lexicographically("zebra", "monkey")
    compare_lexicographically("code", "code")
