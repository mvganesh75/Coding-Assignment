"""
Assignment 15 - Questions 2 to 6:
- Q2: Check key existence
- Q3: Count entries
- Q4: Merge two dictionaries
- Q5: Dictionary comprehension (number -> square)
- Q6: Reverse dictionary (swap keys and values)
"""


def main() -> None:
    batch_a: dict[int, str] = {101: "Alice", 102: "Bob", 103: "Charlie"}
    batch_b: dict[int, str] = {104: "Diana", 105: "Ethan"}

    # Q2: Check Key Existence
    target_id = 102
    if target_id in batch_a:
        print(f"Q2: Student ID {target_id} exists -> {batch_a[target_id]}")
    else:
        print(f"Q2: Student ID {target_id} does not exist.")

    # Q3: Count Entries
    print(f"Q3: Total students in batch_a: {len(batch_a)}")

    # Q4: Merge Two Dictionaries
    merged = batch_a | batch_b
    print("Q4: Merged dictionary:", merged)

    # Q5: Dictionary Comprehension (numbers -> squares)
    squares = {n: n ** 2 for n in range(1, 6)}
    print("Q5: Squares dictionary:", squares)

    # Q6: Reverse Dictionary (swap keys and values: name -> ID)
    reversed_students = {name: sid for sid, name in merged.items()}
    print("Q6: Reversed dictionary (name -> ID):", reversed_students)


if __name__ == "__main__":
    main()
