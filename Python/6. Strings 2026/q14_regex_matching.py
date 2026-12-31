"""14. Pattern Matching using the re module."""

import re


def is_valid_email(email: str) -> bool:
    pattern = r"^[\w.-]+@[\w.-]+\.\w+$"
    return bool(re.match(pattern, email))


def is_digits_only(text: str) -> bool:
    return bool(re.fullmatch(r"\d+", text))


if __name__ == "__main__":
    print("test@example.com valid email?:", is_valid_email("test@example.com"))
    print("invalid-email valid email?:", is_valid_email("invalid-email"))
    print("'12345' digits only?:", is_digits_only("12345"))
    print("'123a5' digits only?:", is_digits_only("123a5"))
