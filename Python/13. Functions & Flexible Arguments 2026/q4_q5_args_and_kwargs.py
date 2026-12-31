"""
Assignment 13 - Questions 4 & 5: *args and **kwargs
"""


# Q4: *args - accepts any number of numbers and returns their sum
def sum_all(*args: float) -> float:
    return sum(args)


# Q5: **kwargs - accepts multiple key-value pairs and prints them formatted
def print_details(**kwargs: object) -> None:
    print("Formatted Details:")
    for key, value in kwargs.items():
        print(f"  - {key}: {value}")


if __name__ == "__main__":
    print("Q4 Sum (1, 2, 3):", sum_all(1, 2, 3))
    print("Q4 Sum (10, 20, 30, 40):", sum_all(10, 20, 30, 40))

    print()
    print_details(name="Alice", role="QA Engineer", experience="3 years", location="Pune")
