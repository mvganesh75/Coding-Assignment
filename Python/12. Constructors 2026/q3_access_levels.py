"""
Assignment 12 - Question 3: Simulating Access Levels
Demonstrates:
- Public attributes (normal naming)
- Protected attributes (_name convention)
- Private attributes (__name name mangling)
"""


class Account:
    def __init__(self, owner: str, branch: str, pin: str) -> None:
        self.owner = owner          # Public
        self._branch = branch       # Protected (convention)
        self.__pin = pin            # Private (name-mangled to _Account__pin)

    def show_pin_inside(self) -> str:
        return self.__pin


if __name__ == "__main__":
    acc = Account("Dana", "Main Branch", "4321")

    # Public access: works directly
    print("Public owner   :", acc.owner)

    # Protected access: accessible, but convention signals "internal use"
    print("Protected branch:", acc._branch)

    # Private access: direct access raises AttributeError
    try:
        print(acc.__pin)
    except AttributeError as exc:
        print(f"Direct private access failed: {exc}")

    # Accessible via public method or name-mangled attribute
    print("Via method     :", acc.show_pin_inside())
    print("Via mangled name:", acc._Account__pin)
