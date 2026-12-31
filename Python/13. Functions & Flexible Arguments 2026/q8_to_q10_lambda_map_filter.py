"""
Assignment 13 - Questions 8, 9, 10: Lambda, Map, and Filter
"""

if __name__ == "__main__":
    # Q8: Lambda functions to add two numbers and square a number
    add_lambda = lambda x, y: x + y
    square_lambda = lambda x: x ** 2

    print("Q8 Lambda add(5, 3)   :", add_lambda(5, 3))
    print("Q8 Lambda square(6)   :", square_lambda(6))

    numbers = [1, 2, 3, 4, 5, 6, 7, 8]

    # Q9: map() to square all elements in a list
    squared_list = list(map(lambda n: n ** 2, numbers))
    print("Q9 map() squared list :", squared_list)

    # Q10: filter() to extract even numbers from a list
    even_list = list(filter(lambda n: n % 2 == 0, numbers))
    print("Q10 filter() even nums:", even_list)
