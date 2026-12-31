"""8. Password Validation System: At least 8 characters and contains a number."""


class UserAccount:
    def __init__(self, username: str, password: str) -> None:
        self.username = username
        self.password = password

    @property
    def password(self) -> str:
        return self._password

    @password.setter
    def password(self, value: str) -> None:
        if len(value) < 8:
            raise ValueError("Password must be at least 8 characters long.")
        if not any(ch.isdigit() for ch in value):
            raise ValueError("Password must contain at least one number.")
        self._password = value


if __name__ == "__main__":
    user = UserAccount("jala_user", "SecurePass1")
    print(f"Account created for {user.username}.")

    for bad_pw in ["short1", "NoNumbersHere"]:
        try:
            user.password = bad_pw
        except ValueError as err:
            print(f"Rejected {bad_pw!r}: {err}")
