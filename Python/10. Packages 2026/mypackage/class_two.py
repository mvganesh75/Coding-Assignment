"""
Assignment 10 - Questions 1 & 7: ClassTwo module inside mypackage.
Demonstrates a relative import of ClassOne from the same package.
"""

from .class_one import ClassOne


class ClassTwo:
    def __init__(self, role: str) -> None:
        self.role = role
        print(f"ClassTwo constructor called with role: {self.role}")

    def get_role_message(self) -> str:
        return f"ClassTwo role is: {self.role}"

    def collaborate_with_one(self, person_name: str) -> str:
        # Uses ClassOne imported via relative import (.class_one)
        helper = ClassOne(person_name)
        return f"{helper.greet()} | {self.get_role_message()}"
