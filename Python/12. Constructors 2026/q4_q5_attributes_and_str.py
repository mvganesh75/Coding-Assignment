"""
Assignment 12 - Questions 4 & 5: Constructor Attributes & __str__()
- Q4: Demonstrates how __init__ initializes instance attributes and prints all attributes.
- Q5: Overrides __str__() for readable object representation.
"""


class Book:
    def __init__(self, title: str, author: str, pages: int) -> None:
        self.title = title
        self.author = author
        self.pages = pages

    def __str__(self) -> str:
        return f"'{self.title}' by {self.author} ({self.pages} pages)"


if __name__ == "__main__":
    book = Book("Clean Code", "Robert C. Martin", 464)

    # Q4: Access attributes directly and via __dict__
    print("Direct access -> Title:", book.title, "| Author:", book.author, "| Pages:", book.pages)
    print("All attributes (__dict__):", book.__dict__)

    # Q5: Readable output using __str__()
    print("Formatted output (str):", book)
