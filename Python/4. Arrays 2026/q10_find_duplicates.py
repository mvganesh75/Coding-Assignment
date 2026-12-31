"""10. Find Duplicate Elements in a list."""


def find_duplicates(items: list[int]) -> list[int]:
    seen = set()
    duplicates = []
    for item in items:
        if item in seen and item not in duplicates:
            duplicates.append(item)
        seen.add(item)
    return duplicates


if __name__ == "__main__":
    sample = [1, 2, 3, 2, 4, 5, 1, 6, 3]
    print("List:", sample)
    print("Duplicates:", find_duplicates(sample))
