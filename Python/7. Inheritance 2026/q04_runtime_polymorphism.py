"""4. Superclass Reference Behavior (Runtime Polymorphism)."""

from q01_03_hierarchy_methods import A, B, C


def main() -> None:
    # Variable typed as superclass A holding subclass instances B and C
    ref: A

    ref = B()
    ref.common_method()  # Dispatches to B.common_method at runtime

    ref = C()
    ref.common_method()  # Dispatches to C.common_method at runtime


if __name__ == "__main__":
    main()
