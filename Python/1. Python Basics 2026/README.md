# Assignment 1: Python Basics & Variables

## Overview & Conceptual Notes

- **Comments (`#` and `'''...'''` / `"""..."""`)**: Comments are ignored by the Python interpreter. They document why code exists, clarify complex logic, and help teams maintain codebases.
- **Basic Data Types**: Python provides `int` (integers), `float` (floating-point numbers), `bool` (`True`/`False`), and `str` (text). Python does not have a dedicated `char` type; a single character is simply a `str` of length 1.
- **Local vs. Global Scope**: Variables created outside functions live in the global scope. Assigning to a variable inside a function creates a local variable by default unless `global <name>` is declared.
- **Dynamic Typing**: Variables in Python are references to objects, not statically typed containers. A single variable name can be rebound to values of different types at runtime.

## Files Created

| Question | Description | File |
| --- | --- | --- |
| 1 | Print your name on the console | [q01_print_name.py](q01_print_name.py) |
| 2 | Single-line and multi-line comments | [q02_comments.py](q02_comments.py) |
| 3 | Basic data types (`int`, `float`, `bool`, `str`) | [q03_data_types.py](q03_data_types.py) |
| 4 | Local vs. global variables and `global` keyword | [q04_local_global_variables.py](q04_local_global_variables.py) |
| 5 | Type checking & dynamic typing | [q05_dynamic_typing.py](q05_dynamic_typing.py) |
| 6 | User input for name and age | [q06_user_input.py](q06_user_input.py) |
