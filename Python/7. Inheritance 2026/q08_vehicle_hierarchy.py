"""8. Real-World Example: Vehicle -> Car -> ElectricCar."""


class Vehicle:
    def __init__(self, brand: str) -> None:
        self.brand = brand

    def start_engine(self) -> None:
        print(f"{self.brand} Vehicle: Starting generic engine.")


class Car(Vehicle):
    def start_engine(self) -> None:
        print(f"{self.brand} Car: Turning ignition key to start fuel engine.")


class ElectricCar(Car):
    def start_engine(self) -> None:
        print(f"{self.brand} ElectricCar: Powering on silent electric motor.")


if __name__ == "__main__":
    fleet: list[Vehicle] = [
        Vehicle("Generic"),
        Car("Toyota"),
        ElectricCar("Tesla"),
    ]
    for vehicle in fleet:
        vehicle.start_engine()
