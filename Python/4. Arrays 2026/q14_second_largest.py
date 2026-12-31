"""14. Find the Second Largest Element in a list."""


def second_largest(items: list[int]) -> int:
    unique_items = set(items)
    if len(unique_items) < 2:
        raise ValueError("List must contain at least two distinct elements.")
    first = second = float("-inf")
    for num in unique_items:
        if num > first:
            second = first
            first = num
        elif num > second:
            second = num
    return int(second)


if __name__ == "__main__":
    sample = [12, 35, 1, 10, 34, 1]
    print("List:", sample)
    print("Second largest:", second_largest(sample))
