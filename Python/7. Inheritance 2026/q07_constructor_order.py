"""7. Constructor (__init__) Call Order in multilevel inheritance."""


class A:
    def __init__(self) -> None:
        print("Constructor A executed")


class B(A):
    def __init__(self) -> None:
        super().__init__()
        print("Constructor B executed")


class C(B):
    def __init__(self) -> None:
        super().__init__()
        print("Constructor C executed")


if __name__ == "__main__":
    print("Creating object of Class C:")
    _ = C()
