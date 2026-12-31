"""
Assignment 12 - Question 7: Real-World Example (Employee)
Class Employee with constructor initializing name, emp_id, and salary.
"""


class Employee:
    def __init__(self, name: str, emp_id: int, salary: float) -> None:
        self.name = name
        self.emp_id = emp_id
        self.salary = salary

    def __str__(self) -> str:
        return f"Employee[ID={self.emp_id}, Name={self.name}, Salary=${self.salary:,.2f}]"


if __name__ == "__main__":
    employees = [
        Employee("Alice Johnson", 101, 75000.0),
        Employee("Bob Smith", 102, 82500.0),
        Employee("Charlie Brown", 103, 68000.0),
    ]

    for emp in employees:
        print(emp)
