"""5. Bank Account System with deposit, withdraw, and non-negative balance validation."""


class BankAccount:
    def __init__(self, account_holder: str, initial_balance: float = 0.0) -> None:
        if initial_balance < 0:
            raise ValueError("Initial balance cannot be negative.")
        self.account_holder = account_holder
        self._balance = initial_balance

    @property
    def balance(self) -> float:
        return self._balance

    def deposit(self, amount: float) -> None:
        if amount <= 0:
            print("Error: Deposit amount must be positive.")
            return
        self._balance += amount
        print(f"Deposited {amount:.2f}. New balance: {self._balance:.2f}")

    def withdraw(self, amount: float) -> None:
        if amount <= 0:
            print("Error: Withdrawal amount must be positive.")
            return
        if amount > self._balance:
            print("Error: Insufficient funds. Withdrawal denied.")
            return
        self._balance -= amount
        print(f"Withdrew {amount:.2f}. New balance: {self._balance:.2f}")


if __name__ == "__main__":
    account = BankAccount("Neha", 1000.0)
    account.deposit(500.0)
    account.withdraw(300.0)
    account.withdraw(2000.0)
    print("Final balance:", account.balance)
