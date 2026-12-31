"""16. Verify whether a list contains both 12 and 23."""


def contains_12_and_23(items: list[int]) -> bool:
    return 12 in items and 23 in items


if __name__ == "__main__":
    sample1 = [10, 12, 18, 23, 30]
    sample2 = [10, 12, 18, 30]
    print(f"{sample1} contains 12 and 23? {contains_12_and_23(sample1)}")
    print(f"{sample2} contains 12 and 23? {contains_12_and_23(sample2)}")
