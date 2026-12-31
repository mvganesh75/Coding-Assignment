"""
Assignment 10 - Questions 3, 4, 5, 6, 7, 8: Main program using mypackage.
Demonstrates:
- Full module import: import mypackage.class_one
- Specific class import: from mypackage.class_two import ClassTwo
- Alias import: import mypackage.class_one as c1
- Package-level import via __init__.py: from mypackage import ClassOne, ClassTwo
- Relative import usage inside ClassTwo
"""

import mypackage.class_one
import mypackage.class_one as c1
from mypackage.class_two import ClassTwo
from mypackage import ClassOne as PkgClassOne


def main() -> None:
    print("--- 1. Using import mypackage.class_one ---")
    obj1 = mypackage.class_one.ClassOne("Alice")
    print(obj1.greet())

    print("\n--- 2. Using from mypackage.class_two import ClassTwo ---")
    obj2 = ClassTwo("Developer")
    print(obj2.get_role_message())

    print("\n--- 3. Using alias import (import mypackage.class_one as c1) ---")
    obj3 = c1.ClassOne("Bob")
    print(obj3.greet())

    print("\n--- 4. Using package-level import via __init__.py ---")
    obj4 = PkgClassOne("Charlie")
    print(obj4.greet())

    print("\n--- 5. Using relative import inside ClassTwo ---")
    print(obj2.collaborate_with_one("Dana"))


if __name__ == "__main__":
    main()
