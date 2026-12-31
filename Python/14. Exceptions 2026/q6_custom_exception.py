"""
Assignment 14 - Question 6: Create Your Own Exception
Custom exception InsufficientBalanceError used in a bank withdrawal system.
"""


class InsufficientBalanceError(Exception):
    def __init__(self, balance: float, amount: float) -> None:
        self.balance = balance
        self.amount = amount
        super().__init__(
            f"Insufficient balance: tried to withdraw {amount:.2f}, available {balance:.2f}."
        )


class BankAccount:
    def __init__(self, owner: str, balance: float) -> None:
        self.owner = owner
        self.balance = balance

    def withdraw(self, amount: float) -> None:
        if amount > self.balance:
            raise InsufficientBalanceError(self.balance, amount)
        self.balance -= amount
        print(f"Withdrew {amount:.2f}. Remaining balance: {self.balance:.2f}")


if __name__ == "__main__":
    account = BankAccount("Alice", 500.0)
    try:
        account.withdraw(200.0)
        account.withdraw(400.0)
    except InsufficientBalanceError as exc:
        print(f"Transaction failed: {exc}")
