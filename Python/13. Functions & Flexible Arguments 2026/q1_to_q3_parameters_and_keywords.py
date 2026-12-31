"""
Assignment 13 - Questions 1, 2, 3: Parameters, Default Parameters, and Keyword Arguments
"""


# Q1: Function with parameters returning sum of two numbers
def add_numbers(a: float, b: float) -> float:
    return a + b


# Q2: Function with default greeting parameter
def greet(name: str, message: str = "Hello") -> str:
    return f"{message}, {name}!"


# Q3: Function demonstrating keyword arguments in different orders
def describe_person(name: str, age: int, city: str) -> None:
    print(f"Name: {name}, Age: {age}, City: {city}")


if __name__ == "__main__":
    print("Q1 Sum:", add_numbers(12, 8))

    print("Q2 Default greeting:", greet("Alice"))
    print("Q2 Custom greeting :", greet("Bob", "Welcome"))

    print("Q3 Keyword arguments in different orders:")
    describe_person(name="Charlie", age=25, city="Hyderabad")
    describe_person(city="Bengaluru", name="Dana", age=28)
