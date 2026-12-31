"""
Assignment 10 - Question 2.1: Package initialization file.
Makes Python treat `mypackage/` as a package and exposes classes for easier access.
"""

from .class_one import ClassOne
from .class_two import ClassTwo

__all__ = ["ClassOne", "ClassTwo"]
