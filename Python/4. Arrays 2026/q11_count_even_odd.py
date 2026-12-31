"""11. Count Even and Odd Numbers in a list."""


def count_even_odd(items: list[int]) -> tuple[int, int]:
    even_count = sum(1 for item in items if item % 2 == 0)
    odd_count = len(items) - even_count
    return even_count, odd_count


if __name__ == "__main__":
    sample = [1, 2, 3, 4, 5, 6, 7, 8, 9]
    evens, odds = count_even_odd(sample)
    print(f"List: {sample} -> Even: {evens}, Odd: {odds}")
