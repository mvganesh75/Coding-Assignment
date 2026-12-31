"""3. Find Index of an Element in a list."""


def find_index(items: list[int], target: int) -> int:
    for idx, value in enumerate(items):
        if value == target:
            return idx
    return -1


if __name__ == "__main__":
    sample = [12, 25, 37, 48, 59]
    target = int(input("Enter element to search: "))
    index = find_index(sample, target)
    if index != -1:
        print(f"Element {target} found at index {index}.")
    else:
        print(f"Element {target} not found in the list.")
