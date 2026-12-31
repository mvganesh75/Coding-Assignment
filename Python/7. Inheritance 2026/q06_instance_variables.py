"""6. Instance Variables Behavior across inheritance and superclass reference."""


class A:
    def __init__(self) -> None:
        self.value = "Value from A"


class B(A):
    def __init__(self) -> None:
        super().__init__()
        self.value = "Value from B"


class C(B):
    def __init__(self) -> None:
        super().__init__()
        self.value = "Value from C"


if __name__ == "__main__":
    obj_a = A()
    obj_b = B()
    obj_c = C()

    print("obj_a.value:", obj_a.value)
    print("obj_b.value:", obj_b.value)
    print("obj_c.value:", obj_c.value)

    # In Python, instance attributes live on the object itself (`self.__dict__`).
    # A superclass-typed reference still points to the actual B or C instance.
    ref: A = B()
    print("ref (holding B).value:", ref.value)

    ref = C()
    print("ref (holding C).value:", ref.value)
