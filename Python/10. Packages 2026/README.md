# Assignment 10: Packages & Modules in Python

## Created Structure
```text
10. Packages 2026/
├── main.py
├── README.md
└── mypackage/
    ├── __init__.py
    ├── class_one.py
    └── class_two.py
```

## Answers & Explanations

1. **Create Two Classes in Separate Files (`class_one.py`, `class_two.py`)**
   - `ClassOne` defines `__init__(self, name)` and `greet()`.
   - `ClassTwo` defines `__init__(self, role)`, `get_role_message()`, and `collaborate_with_one()`.

2. **Create a Package Folder & `__init__.py`**
   - `mypackage/` contains `__init__.py`, which marks the directory as a Python package and re-exports `ClassOne` and `ClassTwo` for convenient package-level imports (`from mypackage import ClassOne, ClassTwo`).

3–6. **Importing, Using Classes, and Alias Imports (`main.py`)**
   - `import mypackage.class_one`
   - `from mypackage.class_two import ClassTwo`
   - `import mypackage.class_one as c1` (alias import)
   - Instantiates both classes, runs constructors, and prints method outputs.

7. **Relative Imports**
   - Inside `mypackage/class_two.py`, `from .class_one import ClassOne` imports `ClassOne` relative to the current package.

8. **Real-World Structure**
   - Organized cleanly with `main.py` at the project root and `mypackage/` holding `__init__.py` and module files.
