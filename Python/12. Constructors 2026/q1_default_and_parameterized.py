"""
Assignment 12 - Question 1: Default and Parameterized Constructors
Simulates a default constructor, a one-argument constructor, and a two-argument constructor
using default parameter values inside __init__().
"""


class Student:
    def __init__(self, name: str = "Unknown", age: int = 0) -> None:
        self.name = name
        self.age = age

    def display(self) -> None:
        print(f"Student(name={self.name!r}, age={self.age})")


if __name__ == "__main__":
    s_default = Student()
    s_one_arg = Student("Alice")
    s_two_args = Student("Bob", 21)

    s_default.display()
    s_one_arg.display()
    s_two_args.display()
