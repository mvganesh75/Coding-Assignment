"""4. Check Element Presence in a list."""


def contains_element(items: list[int], target: int) -> bool:
    return target in items


if __name__ == "__main__":
    sample = [5, 10, 15, 20, 25]
    print("List:", sample)
    print("Contains 15?", contains_element(sample, 15))
    print("Contains 99?", contains_element(sample, 99))
