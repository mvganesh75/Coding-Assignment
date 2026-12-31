"""17. Return a list containing only unique elements (no duplicates)."""


def unique_elements_only(items: list[int]) -> list[int]:
    return list(dict.fromkeys(items))


if __name__ == "__main__":
    sample = [4, 5, 4, 6, 7, 5, 8]
    print("Original:", sample)
    print("Unique elements:", unique_elements_only(sample))
