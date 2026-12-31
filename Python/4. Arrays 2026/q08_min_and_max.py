"""8. Find Minimum and Maximum values in a list."""


def find_min_max(items: list[int]) -> tuple[int, int]:
    if not items:
        raise ValueError("List cannot be empty.")
    minimum = maximum = items[0]
    for item in items[1:]:
        if item < minimum:
            minimum = item
        if item > maximum:
            maximum = item
    return minimum, maximum


if __name__ == "__main__":
    sample = [34, 12, 89, 5, 42]
    low, high = find_min_max(sample)
    print(f"List: {sample} -> Min: {low}, Max: {high}")
