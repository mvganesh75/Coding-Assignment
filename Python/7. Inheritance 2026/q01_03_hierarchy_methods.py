"""1-3. Class Hierarchy (A -> B -> C), Specific & Overridden Methods, and Driver Code."""


class A:
    def method_a1(self) -> None:
        print("A: method_a1 (specific to A)")

    def method_a2(self) -> None:
        print("A: method_a2 (specific to A)")

    def common_method(self) -> None:
        print("A: common_method")


class B(A):
    def method_b1(self) -> None:
        print("B: method_b1 (specific to B)")

    def method_b2(self) -> None:
        print("B: method_b2 (specific to B)")

    def common_method(self) -> None:
        print("B: common_method (overridden in B)")


class C(B):
    def method_c1(self) -> None:
        print("C: method_c1 (specific to C)")

    def method_c2(self) -> None:
        print("C: method_c2 (specific to C)")

    def common_method(self) -> None:
        print("C: common_method (overridden in C)")


if __name__ == "__main__":
    obj_a = A()
    obj_b = B()
    obj_c = C()

    print("--- Object of Class A ---")
    obj_a.method_a1()
    obj_a.method_a2()
    obj_a.common_method()

    print("\n--- Object of Class B ---")
    obj_b.method_a1()
    obj_b.method_a2()
    obj_b.method_b1()
    obj_b.method_b2()
    obj_b.common_method()

    print("\n--- Object of Class C ---")
    obj_c.method_a1()
    obj_c.method_a2()
    obj_c.method_b1()
    obj_c.method_b2()
    obj_c.method_c1()
    obj_c.method_c2()
    obj_c.common_method()
