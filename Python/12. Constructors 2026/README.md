# Assignment 12: Constructors in Python

## Created Files
- `q1_default_and_parameterized.py` — Simulates default, 1-arg, and 2-arg constructors using default values in `__init__`.
- `q2_super_constructor.py` — Calls parent constructor using `super().__init__(...)`.
- `q3_access_levels.py` — Demonstrates public, protected (`_`), and private (`__` name mangling) attributes.
- `q4_q5_attributes_and_str.py` — Demonstrates instance attribute initialization (`__dict__`) and overriding `__str__()`.
- `q6_constructor_args.py` — Constructor accepting variable arguments via `*args`.
- `q7_employee_example.py` — Real-world `Employee` class with `name`, `emp_id`, and `salary`.

## Answers & Key Concepts

### 1. Default & Parameterized Constructors
Python does not support multiple overloaded `__init__` methods directly (the last definition overwrites earlier ones). Instead, default parameter values (e.g., `def __init__(self, name="Unknown", age=0)`) allow calling the constructor with 0, 1, or 2 arguments.

### 2. Calling Parent Constructor
`super().__init__(...)` invokes the parent class constructor from the child class so inherited attributes are initialized properly before adding child-specific attributes.

### 3. Access Levels in Python
- **Public (`self.owner`)**: Freely accessible anywhere.
- **Protected (`self._branch`)**: Accessible from outside, but the single leading underscore signals internal/subclass use by convention.
- **Private (`self.__pin`)**: Python applies **name mangling** (`_ClassName__pin`), so `obj.__pin` raises `AttributeError` from outside the class.

### 4–5. Instance Attributes & `__str__()`
`__init__` binds attributes to `self` (stored in `self.__dict__`). Overriding `__str__()` provides a clean, human-readable string when `print(obj)` or `str(obj)` is called.

### 6–7. `*args` & `Employee` Example
Using `*args` in `__init__` lets a constructor accept any number of positional arguments. The `Employee` class models a real-world entity with `name`, `emp_id`, and `salary`.
