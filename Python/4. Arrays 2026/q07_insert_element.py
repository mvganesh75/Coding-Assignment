"""7. Insert an Element at a specific index in a list."""


def insert_at(items: list[int], index: int, value: int) -> list[int]:
    result = items.copy()
    result.insert(index, value)
    return result


if __name__ == "__main__":
    sample = [10, 20, 40, 50]
    print("Original:", sample)
    print("After inserting 30 at index 2:", insert_at(sample, 2, 30))
