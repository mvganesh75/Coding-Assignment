"""4. Local vs Global Variables: Demonstrate variable scope and the global keyword."""

message = "Global value"


def demonstrate_local_shadowing() -> None:
    """Define a local variable with the same name and print both."""
    message = "Local value"
    print("Inside demonstrate_local_shadowing() - local message:", message)
    print("Inside demonstrate_local_shadowing() - global message:", globals()["message"])


def modify_global_variable() -> None:
    """Modify the global variable using the global keyword."""
    global message
    message = "Modified global value"
    print("Inside modify_global_variable() - message:", message)


def main() -> None:
    print("Before function calls - global message:", message)
    demonstrate_local_shadowing()
    print("After local shadowing - global message:", message)
    modify_global_variable()
    print("After modify_global_variable() - global message:", message)


if __name__ == "__main__":
    main()
