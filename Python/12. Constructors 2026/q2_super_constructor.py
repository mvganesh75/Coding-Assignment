"""
Assignment 12 - Question 2: Calling Parent Constructor
Child class calls Parent's __init__ using super() and initializes additional attributes.
"""


class Person:
    def __init__(self, name: str, age: int) -> None:
        self.name = name
        self.age = age
        print("Person constructor executed.")


class GraduateStudent(Person):
    def __init__(self, name: str, age: int, degree: str) -> None:
        super().__init__(name, age)
        self.degree = degree
        print("GraduateStudent constructor executed.")

    def show_details(self) -> None:
        print(f"Name: {self.name}, Age: {self.age}, Degree: {self.degree}")


if __name__ == "__main__":
    grad = GraduateStudent("Charlie", 24, "M.Sc. Computer Science")
    grad.show_details()
