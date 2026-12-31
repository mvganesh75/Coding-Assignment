"""5. Class Variable vs Instance Variable."""


class Employee:
    company_name = "JALA Technologies"  # Class variable (shared across instances)

    def __init__(self, name: str) -> None:
        self.name = name  # Instance variable (unique per instance)


if __name__ == "__main__":
    e1 = Employee("Alice")
    e2 = Employee("Bob")

    print(f"e1: name={e1.name}, company={e1.company_name}")
    print(f"e2: name={e2.name}, company={e2.company_name}")

    # Modifying instance variable affects only that instance
    e1.name = "Alicia"
    # Modifying class variable via class affects all instances that don't shadow it
    Employee.company_name = "JALA Corp"

    print("After updates:")
    print(f"e1: name={e1.name}, company={e1.company_name}")
    print(f"e2: name={e2.name}, company={e2.company_name}")
