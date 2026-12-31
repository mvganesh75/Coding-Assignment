# Assignment 9: Abstract Classes in Python

## Created Files
- `q1_to_q6_abstract_class.py` — Demonstrates abstract & non-abstract methods, child class implementation, inherited non-abstract method calls, multiple abstract methods, and direct instantiation error handling.
- `q7_shape_example.py` — Real-world `Shape` abstract class with `Circle` and `Rectangle` subclasses.
- `q8_partial_implementation.py` — Demonstrates partial implementation of abstract methods in a subclass.

## Answers & Explanations

### 1. Abstract and Non-Abstract Methods
An abstract class in Python inherits from `abc.ABC`. Abstract methods are decorated with `@abstractmethod` and have no concrete implementation (`pass`), whereas normal (non-abstract) methods contain a regular method body.

### 2–4. Child Class & Method Access
A subclass (e.g., `Car(Vehicle)`) implements all abstract methods. Creating an object of `Car` allows calling both the inherited non-abstract method (`non_abstract_info()`) and the overridden abstract methods (`start_engine()`, `fuel_type()`).

### 5. Attempting to Instantiate an Abstract Class
Trying to instantiate `Vehicle()` directly raises:
```text
TypeError: Can't instantiate abstract class Vehicle without an implementation for abstract methods 'fuel_type', 'start_engine'
```
**Why it happens:** Python's `ABCMeta` metaclass tracks all `@abstractmethod` entries in `__abstractmethods__`. As long as that set is non-empty, instantiation is blocked to enforce the contract that subclasses must provide concrete implementations.

### 6. Multiple Abstract Methods
Adding a second `@abstractmethod` (`fuel_type`) forces every concrete subclass to implement both `start_engine` and `fuel_type`.

### 7. Real-World Example (`Shape`)
`Shape` defines `@abstractmethod def area(self)` and a concrete `display(self)` method. `Circle` computes $\pi r^2$ and `Rectangle` computes $\text{width} \times \text{height}$.

### 8. Partial Implementation
If a subclass like `PartialSmartLight` implements only `turn_on()` and skips `turn_off()`, Python still treats `PartialSmartLight` as an abstract class and raises `TypeError` if you try to instantiate it. A further subclass (`CompleteSmartLight`) must implement the remaining method(s) before objects can be created.
