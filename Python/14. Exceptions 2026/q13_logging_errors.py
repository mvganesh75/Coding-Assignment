"""
Assignment 14 - Question 13 (numbered '3. Logging Errors' in PDF): Logging Errors
Uses Python's logging module to log exceptions instead of printing them.
"""

import logging
from pathlib import Path

LOG_PATH = Path(__file__).parent / "errors.log"

logging.basicConfig(
    level=logging.ERROR,
    format="%(asctime)s - %(levelname)s - %(message)s",
    handlers=[
        logging.FileHandler(LOG_PATH, encoding="utf-8"),
        logging.StreamHandler(),
    ],
)


def divide_and_log(a: float, b: float) -> float | None:
    try:
        return a / b
    except ZeroDivisionError:
        logging.exception("Division by zero occurred while dividing %s by %s", a, b)
        return None


if __name__ == "__main__":
    divide_and_log(10, 0)
