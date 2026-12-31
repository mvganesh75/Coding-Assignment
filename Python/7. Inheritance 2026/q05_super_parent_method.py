"""5. Access Parent Method using super() inside overridden methods."""


class A:
    def common_method(self) -> None:
        print("A: common_method")


class B(A):
    def common_method(self) -> None:
        super().common_method()
        print("B: common_method")


class C(B):
    def common_method(self) -> None:
        super().common_method()
        print("C: common_method")


if __name__ == "__main__":
    print("Calling common_method() on C (chains through B and A via super()):")
    c = C()
    c.common_method()
