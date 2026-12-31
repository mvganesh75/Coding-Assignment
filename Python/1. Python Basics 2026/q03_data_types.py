"""3. Working with Basic Data Types: Integer, Float, Boolean, and String."""


def main() -> None:
    age = 25                    # Integer
    pi_value = 3.14159          # Float
    is_active = True            # Boolean
    grade = "A"                 # String (single-character string)

    for label, value in [
        ("Integer", age),
        ("Float", pi_value),
        ("Boolean", is_active),
        ("String (single char)", grade),
    ]:
        print(f"{label}: value={value!r}, type={type(value).__name__}")


if __name__ == "__main__":
    main()
