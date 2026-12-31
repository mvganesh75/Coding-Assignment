"""2. Average of Elements in a list of integers."""


def average_elements(numbers: list[int]) -> float:
    if not numbers:
        raise ValueError("Cannot compute average of an empty list.")
    return sum(numbers) / len(numbers)


if __name__ == "__main__":
    sample = [10, 20, 30, 40, 50]
    print("List:", sample)
    print("Average:", average_elements(sample))
