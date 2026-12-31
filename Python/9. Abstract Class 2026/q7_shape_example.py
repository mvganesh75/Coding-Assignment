"""
Assignment 9 - Question 7: Real-World Example (Shape)
Abstract class Shape with abstract method area() and non-abstract method display().
Subclasses Circle and Rectangle implement area().
"""

import math
from abc import ABC, abstractmethod


class Shape(ABC):
    @abstractmethod
    def area(self) -> float:
        pass

    def display(self) -> None:
        print(f"{self.__class__.__name__} area = {self.area():.2f}")


class Circle(Shape):
    def __init__(self, radius: float) -> None:
        self.radius = radius

    def area(self) -> float:
        return math.pi * (self.radius ** 2)


class Rectangle(Shape):
    def __init__(self, width: float, height: float) -> None:
        self.width = width
        self.height = height

    def area(self) -> float:
        return self.width * self.height


if __name__ == "__main__":
    circle = Circle(5)
    rectangle = Rectangle(4, 6)

    circle.display()
    rectangle.display()
