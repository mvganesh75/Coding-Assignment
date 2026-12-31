"""
Assignment 10 - Question 1: ClassOne module inside mypackage.
"""


class ClassOne:
    def __init__(self, name: str) -> None:
        self.name = name
        print(f"ClassOne constructor called for: {self.name}")

    def greet(self) -> str:
        return f"Hello from ClassOne, {self.name}!"
