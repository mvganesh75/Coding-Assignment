"""15. Return the Difference Between Max and Min elements in a list."""


def max_min_difference(items: list[int]) -> int:
    if not items:
        raise ValueError("List cannot be empty.")
    return max(items) - min(items)


if __name__ == "__main__":
    sample = [15, 3, 27, 8, 42]
    print("List:", sample)
    print("Difference (Max - Min):", max_min_difference(sample))
