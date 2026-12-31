"""13. Remove Duplicates and return a new list."""


def remove_duplicates(items: list[int]) -> list[int]:
    unique = []
    seen = set()
    for item in items:
        if item not in seen:
            unique.append(item)
            seen.add(item)
    return unique


if __name__ == "__main__":
    sample = [10, 20, 10, 30, 40, 20, 50]
    print("Original:", sample)
    print("Without duplicates:", remove_duplicates(sample))
