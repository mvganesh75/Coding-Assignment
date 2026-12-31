"""
Assignment 9: Abstract Classes in Python (Questions 1 to 6)
- Q1: Abstract class inheriting from ABC with abstract & non-abstract methods
- Q2: Child class implementing all abstract methods
- Q3: Access non-abstract method via child object
- Q4: Call abstract method implementation via child object
- Q5: Attempt to instantiate abstract class directly (demonstrates TypeError)
- Q6: Multiple abstract methods implemented by child class
"""

from abc import ABC, abstractmethod


# Q1 & Q6: Abstract class with multiple abstract methods and a non-abstract method
class Vehicle(ABC):
    def non_abstract_info(self) -> None:
        print("This is a non-abstract method in the Vehicle abstract class.")

    @abstractmethod
    def start_engine(self) -> None:
        """Abstract method without implementation."""
        pass

    @abstractmethod
    def fuel_type(self) -> str:
        """Second abstract method (Q6) without implementation."""
        pass


# Q2 & Q6: Child class implementing all abstract methods
class Car(Vehicle):
    def start_engine(self) -> None:
        print("Car engine started with a key ignition.")

    def fuel_type(self) -> str:
        return "Petrol"


if __name__ == "__main__":
    # Q3: Access non-abstract method via child object
    car = Car()
    car.non_abstract_info()

    # Q4 & Q6: Call implemented abstract methods via child object
    car.start_engine()
    print(f"Fuel type: {car.fuel_type()}")

    # Q5: Attempt to instantiate abstract class directly
    try:
        v = Vehicle()
    except TypeError as exc:
        print(f"Cannot instantiate abstract class directly: {exc}")
