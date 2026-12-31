"""1. Create a Simple Class Student with getter and setter methods."""


class Student:
    def __init__(self, name: str = "", age: int = 0) -> None:
        self._name = name
        self._age = age

    def set_name(self, name: str) -> None:
        self._name = name

    def get_name(self) -> str:
        return self._name

    def set_age(self, age: int) -> None:
        self._age = age

    def get_age(self) -> int:
        return self._age


if __name__ == "__main__":
    student = Student()
    student.set_name("Ananya")
    student.set_age(21)
    print(f"Name: {student.get_name()}, Age: {student.get_age()}")
