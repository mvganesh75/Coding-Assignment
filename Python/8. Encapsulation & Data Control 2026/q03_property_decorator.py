"""3. Property Decorator: Rewrite Student using @property and @setter with validation."""


class Student:
    def __init__(self, name: str, age: int) -> None:
        self.name = name
        self.age = age

    @property
    def name(self) -> str:
        return self._name

    @name.setter
    def name(self, value: str) -> None:
        if not value.strip():
            raise ValueError("Name cannot be empty.")
        self._name = value.strip()

    @property
    def age(self) -> int:
        return self._age

    @age.setter
    def age(self, value: int) -> None:
        if value <= 0:
            raise ValueError("Age must be greater than 0.")
        self._age = value


if __name__ == "__main__":
    student = Student("Meera", 19)
    print(f"Name: {student.name}, Age: {student.age}")
    try:
        student.age = 0
    except ValueError as err:
        print("Validation caught:", err)
