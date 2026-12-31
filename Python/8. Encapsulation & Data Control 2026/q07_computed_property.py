"""7. Computed Property: Rectangle with area calculated via @property."""


class Rectangle:
    def __init__(self, length: float, width: float) -> None:
        self.length = length
        self.width = width

    @property
    def area(self) -> float:
        return self.length * self.width


if __name__ == "__main__":
    rect = Rectangle(10, 5)
    print(f"Length: {rect.length}, Width: {rect.width}, Area: {rect.area}")
    rect.length = 12
    print(f"Updated Length: {rect.length}, New Area: {rect.area}")
