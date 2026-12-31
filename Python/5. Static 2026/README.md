# Assignment 5: Class Variables in Python

## Overview & Conceptual Notes

- **Class Variables (Static-like)**: Defined directly inside the class body and shared by all instances of the class.
- **Instance Variables**: Defined on `self` (typically in `__init__`) and belong to each individual object.
- **Shadowing Behavior**: Reading `obj.var` falls back to `Class.var` if `var` is not in `obj.__dict__`. Assigning `obj.var = value` creates/updates an instance attribute on `obj` without modifying `Class.var`. To update the shared class variable, assign via `Class.var = value`.

## Files Created

| Question | Description | File |
| --- | --- | --- |
| 1 | Define and access class variable via class | [q01_access_via_class.py](q01_access_via_class.py) |
| 2 | Access class variable via instance | [q02_access_via_instance.py](q02_access_via_instance.py) |
| 3 | Modify class variable via instance (shadowing) | [q03_modify_via_instance.py](q03_modify_via_instance.py) |
| 4 | Modify class variable via class | [q04_modify_via_class.py](q04_modify_via_class.py) |
| 5 | Class variable vs. instance variable | [q05_class_vs_instance_var.py](q05_class_vs_instance_var.py) |
| 6 | Shared counter program (`Student`) | [q06_shared_counter.py](q06_shared_counter.py) |
| 7 | Configuration setting example | [q07_configuration_setting.py](q07_configuration_setting.py) |
