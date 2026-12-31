"""4. Read-Only Property: Employee with read-only id."""


class Employee:
    def __init__(self, emp_id: int, name: str) -> None:
        self._id = emp_id
        self.name = name

    @property
    def id(self) -> int:
        return self._id


if __name__ == "__main__":
    emp = Employee(101, "Vikram")
    print(f"Employee ID: {emp.id}, Name: {emp.name}")
    try:
        emp.id = 202  # type: ignore[misc]
    except AttributeError as err:
        print("Cannot modify read-only property:", err)
