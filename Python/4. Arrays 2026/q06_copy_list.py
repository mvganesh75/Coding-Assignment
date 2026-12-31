"""6. Copy elements from one list to another."""


def copy_list(items: list[int]) -> list[int]:
    return [item for item in items]


if __name__ == "__main__":
    original = [1, 2, 3, 4, 5]
    copied = copy_list(original)
    copied.append(6)
    print("Original:", original)
    print("Copied (and modified):", copied)
