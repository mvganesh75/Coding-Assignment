"""2. Validation Using Methods in Student class (age > 0)."""


class Student:
    def __init__(self, name: str, age: int) -> None:
        self._name = name
        self._age = 0
        self.set_age(age)

    def get_name(self) -> str:
        return self._name

    def set_name(self, name: str) -> None:
        self._name = name

    def get_age(self) -> int:
        return self._age

    def set_age(self, age: int) -> None:
        if age <= 0:
            print(f"Error: Invalid age ({age}). Age must be greater than 0.")
            return
        self._age = age


if __name__ == "__main__":
    s = Student("Kiran", 20)
    print(f"Initial -> Name: {s.get_name()}, Age: {s.get_age()}")
    s.set_age(-5)
    print(f"After invalid set -> Age: {s.get_age()}")
    s.set_age(22)
    print(f"After valid set -> Age: {s.get_age()}")
