"""20. Merge Two Lists Without Duplicates."""


def merge_without_duplicates(list_a: list[int], list_b: list[int]) -> list[int]:
    return list(dict.fromkeys(list_a + list_b))


if __name__ == "__main__":
    a = [1, 2, 3, 4]
    b = [3, 4, 5, 6]
    print("List A:", a)
    print("List B:", b)
    print("Merged without duplicates:", merge_without_duplicates(a, b))
