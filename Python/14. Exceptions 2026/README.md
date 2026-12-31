# Assignment 14: Exception Handling in Python

## Created Files
- `q1_generate_exception.py` — Unhandled `ZeroDivisionError` demonstration.
- `q2_q3_try_except_multiple.py` — Single `try/except` and multiple `except` blocks (`ZeroDivisionError`, `ValueError`).
- `q4_q5_raise_exception.py` — Manual `raise` for age validation (`age < 18`) and handling a function that always raises.
- `q6_custom_exception.py` — Custom `InsufficientBalanceError` exception class in a bank withdrawal system.
- `q7_q8_file_exceptions.py` — `try-except-finally` for file cleanup and `FileNotFoundError` handling.
- `q9_to_q12_common_exceptions_and_else.py` — Handling `TypeError`, `AttributeError`, `IndexError`, and using the `else` block.
- `q13_logging_errors.py` — Logging errors with Python's `logging` module (numbered `3. Logging Errors` in the PDF).
- `q14_input_validation.py` — Loop-based input validation until valid data is entered.

## Answers & Key Concepts

- **`try / except / else / finally`**:
  - `try`: Code that may raise an exception.
  - `except`: Handles specific exception types.
  - `else`: Runs **only** if the `try` block completes without raising any exception.
  - `finally`: Always runs (whether an exception occurred or not), ideal for closing files or releasing resources.
- **Custom Exceptions**: Inherit from `Exception` (e.g., `class InsufficientBalanceError(Exception): ...`) and raise with `raise`.
- **`logging.exception(...)`**: Records the error message along with the full stack trace to console and/or log files.
