"""9. Reverse a List."""


def reverse_list(items: list[int]) -> list[int]:
    return items[::-1]


if __name__ == "__main__":
    sample = [1, 2, 3, 4, 5]
    print("Original:", sample)
    print("Reversed:", reverse_list(sample))
