"""
Assignment 12 - Question 6: Constructor with *args
Accepts a variable number of arguments in __init__ and stores them.
"""


class ItemCollection:
    def __init__(self, *args: object) -> None:
        self.items = list(args)

    def show_items(self) -> None:
        print(f"Stored {len(self.items)} item(s): {self.items}")


if __name__ == "__main__":
    c1 = ItemCollection()
    c2 = ItemCollection("Apple", "Banana")
    c3 = ItemCollection(10, 20, 30, 40)

    c1.show_items()
    c2.show_items()
    c3.show_items()
