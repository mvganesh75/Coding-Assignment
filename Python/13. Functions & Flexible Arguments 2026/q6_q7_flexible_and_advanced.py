"""
Assignment 13 - Questions 6 & 7: Flexible Function and Advanced Function
- Q6: Accepts number -> prints square; accepts string -> prints uppercase
- Q7: Combines default arguments, *args, and **kwargs (e.g., total price calculation)
"""


# Q6: Flexible function based on input type
def process_input(value: int | float | str) -> None:
    if isinstance(value, (int, float)) and not isinstance(value, bool):
        print(f"Square of {value}: {value ** 2}")
    elif isinstance(value, str):
        print(f"Uppercase: {value.upper()}")
    else:
        print("Unsupported type provided.")


# Q7: Advanced function combining default arg, *args, and **kwargs
def calculate_total(discount_rate: float = 0.0, *item_prices: float, **extra_fees: float) -> float:
    subtotal = sum(item_prices)
    discounted = subtotal * (1 - discount_rate)
    fees = sum(extra_fees.values())
    total = discounted + fees

    print(f"Subtotal: {subtotal:.2f} | Discount: {discount_rate * 100:.0f}% | Extra fees: {fees:.2f}")
    return total


if __name__ == "__main__":
    print("--- Q6: Flexible Function ---")
    process_input(7)
    process_input("python programming")

    print("\n--- Q7: Advanced Function ---")
    final_amount = calculate_total(0.10, 100.0, 250.0, 50.0, shipping=20.0, tax=18.0)
    print(f"Final Total: {final_amount:.2f}")
