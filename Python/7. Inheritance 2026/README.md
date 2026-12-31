# Assignment 7: Inheritance & Polymorphism in Python

## Overview & Conceptual Notes

- **Multilevel Inheritance (`A -> B -> C`)**: `B` inherits attributes and methods from `A`, and `C` inherits from `B` (and transitively from `A`).
- **Runtime Polymorphism**: In Python, method dispatch is always dynamic based on the runtime type of the object, even when a variable is annotated with a superclass type (`ref: A = C()`).
- **`super()`**: Calls the next class in the Method Resolution Order (MRO), enabling subclasses to extend rather than completely replace parent methods and constructors.
- **Instance Variables**: Unlike Java fields (which are resolved by static reference type), Python instance attributes are stored in `self.__dict__`. When `B.__init__` or `C.__init__` overwrites `self.value`, accessing `ref.value` always reads the value stored on that instance.
- **Constructor Order**: Calling `super().__init__()` at the start of each `__init__` executes `A.__init__` -> `B.__init__` -> `C.__init__`.

## Files Created

| Question(s) | Description | File |
| --- | --- | --- |
| 1–3 | Class hierarchy `A -> B -> C`, specific & overridden methods, driver code | [q01_03_hierarchy_methods.py](q01_03_hierarchy_methods.py) |
| 4 | Superclass reference behavior (runtime polymorphism) | [q04_runtime_polymorphism.py](q04_runtime_polymorphism.py) |
| 5 | Accessing parent method via `super()` | [q05_super_parent_method.py](q05_super_parent_method.py) |
| 6 | Instance variables behavior across hierarchy & superclass reference | [q06_instance_variables.py](q06_instance_variables.py) |
| 7 | Constructor (`__init__`) execution order | [q07_constructor_order.py](q07_constructor_order.py) |
| 8 | Real-world `Vehicle -> Car -> ElectricCar` hierarchy | [q08_vehicle_hierarchy.py](q08_vehicle_hierarchy.py) |
