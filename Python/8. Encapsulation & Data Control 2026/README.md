# Assignment 8: Encapsulation & Data Control in Python

## Overview & Conceptual Notes

- **Encapsulation**: Bundling data and methods that operate on that data within a class, while controlling how attributes are read or modified.
- **Getters/Setters vs. `@property`**: Python prefers `@property` and `@<attr>.setter` over Java-style `get_x()`/`set_x()` methods because callers can use clean attribute syntax (`obj.age = 20`) while still running validation logic.
- **Read-Only & Computed Properties**: Defining `@property` without a setter makes an attribute read-only (assigning raises `AttributeError`) or dynamically computed (like `Rectangle.area`).
- **Internal Variables (`_name`)**: A leading single underscore signals "internal/protected by convention." Python does not strictly block external access, relying on developer discipline ("we're all consenting adults here").

## Files Created

| Question | Description | File |
| --- | --- | --- |
| 1 | Simple `Student` class with getters and setters | [q01_simple_student_class.py](q01_simple_student_class.py) |
| 2 | Validation using methods (`age > 0`) | [q02_validation_methods.py](q02_validation_methods.py) |
| 3 | `@property` and `@setter` with validation | [q03_property_decorator.py](q03_property_decorator.py) |
| 4 | Read-only `id` property on `Employee` | [q04_read_only_property.py](q04_read_only_property.py) |
| 5 | `BankAccount` system with deposit & withdraw validation | [q05_bank_account.py](q05_bank_account.py) |
| 6 | Internal variables (`_var` convention) | [q06_internal_variables.py](q06_internal_variables.py) |
| 7 | Computed `area` property on `Rectangle` | [q07_computed_property.py](q07_computed_property.py) |
| 8 | Password validation system (>= 8 chars & >= 1 digit) | [q08_password_validation.py](q08_password_validation.py) |
