"""5. Remove a Specific Element from a list."""


def remove_element(items: list[int], target: int) -> list[int]:
    return [item for item in items if item != target]


if __name__ == "__main__":
    sample = [10, 20, 30, 20, 40]
    print("Original:", sample)
    print("After removing 20:", remove_element(sample, 20))
