"""1. Sum of Elements in a list of integers."""


def sum_elements(numbers: list[int]) -> int:
    total = 0
    for num in numbers:
        total += num
    return total


if __name__ == "__main__":
    sample = [10, 20, 30, 40, 50]
    print("List:", sample)
    print("Sum:", sum_elements(sample))
