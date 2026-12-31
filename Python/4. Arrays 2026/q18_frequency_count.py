"""18. Count the frequency of each element in a list."""


def frequency_count(items: list[int]) -> dict[int, int]:
    counts: dict[int, int] = {}
    for item in items:
        counts[item] = counts.get(item, 0) + 1
    return counts


if __name__ == "__main__":
    sample = [1, 2, 2, 3, 1, 4, 2, 3]
    print("List:", sample)
    for element, count in frequency_count(sample).items():
        print(f"{element}: {count}")
