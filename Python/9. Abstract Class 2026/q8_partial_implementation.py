"""
Assignment 9 - Question 8: Partial Implementation
A subclass that does NOT implement all abstract methods remains abstract
and cannot be instantiated directly.
"""

from abc import ABC, abstractmethod


class Appliance(ABC):
    @abstractmethod
    def turn_on(self) -> None:
        pass

    @abstractmethod
    def turn_off(self) -> None:
        pass


class PartialSmartLight(Appliance):
    # Implements turn_on(), but omits turn_off()
    def turn_on(self) -> None:
        print("Smart light turned ON.")


class CompleteSmartLight(PartialSmartLight):
    # Implements the remaining abstract method
    def turn_off(self) -> None:
        print("Smart light turned OFF.")


if __name__ == "__main__":
    try:
        incomplete = PartialSmartLight()
    except TypeError as exc:
        print(f"PartialSmartLight instantiation failed: {exc}")

    complete = CompleteSmartLight()
    complete.turn_on()
    complete.turn_off()
