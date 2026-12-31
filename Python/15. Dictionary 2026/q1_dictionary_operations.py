"""
Assignment 15 - Questions 1 to 1.9: Dictionary Operations
- 1.   Create dictionary (Student ID -> Name, 5+ entries)
- 1.1  Add new entries
- 1.2  Update existing values
- 1.3  Access specific student by ID and all student names
- 1.4  Iterate through dictionary (keys and values)
- 1.5  Print only keys
- 1.6  Print only values
- 1.7  Create a nested dictionary
- 1.8  Access nested values (name and age)
- 1.9  Delete elements using del, popitem(), and pop()
"""


def main() -> None:
    # 1. Create a Dictionary with at least 5 entries
    students: dict[int, str] = {
        101: "Alice",
        102: "Bob",
        103: "Charlie",
        104: "Diana",
        105: "Ethan",
    }
    print("1. Initial dictionary:", students)

    # 1.1 Add New Entries
    students[106] = "Fiona"
    students[107] = "George"
    print("1.1 After adding 106 & 107:", students)

    # 1.2 Update Existing Values
    students[103] = "Charles"
    print("1.2 After updating ID 103:", students)

    # 1.3 Access Values
    print("1.3 Student 102:", students[102])
    print("1.3 All student names:", list(students.values()))

    # 1.4 Iterate Through Dictionary
    print("1.4 Iterating through dictionary:")
    for sid, name in students.items():
        print(f"  ID: {sid} -> Name: {name}")

    # 1.5 Print Only Keys
    print("1.5 Only keys (IDs):", list(students.keys()))

    # 1.6 Print Only Values
    print("1.6 Only values (Names):", list(students.values()))

    # 1.7 Create a Nested Dictionary
    nested_students: dict[int, dict[str, object]] = {
        101: {"name": "Alice", "age": 22},
        102: {"name": "Bob", "age": 21},
        103: {"name": "Charles", "age": 23},
    }
    print("1.7 Nested dictionary:", nested_students)

    # 1.8 Access Nested Values
    print("1.8 Student 101 name:", nested_students[101]["name"])
    print("1.8 Student 101 age :", nested_students[101]["age"])

    # 1.9 Delete Elements: del, popitem(), pop()
    del students[101]
    print("1.9 After del students[101]:", students)

    last_removed = students.popitem()
    print(f"1.9 After popitem() (removed {last_removed}):", students)

    popped_name = students.pop(102)
    print(f"1.9 After pop(102) (removed {popped_name!r}):", students)


if __name__ == "__main__":
    main()
