"""12. Find Common Elements Between Two Lists."""


def common_elements(list_a: list[int], list_b: list[int]) -> list[int]:
    set_b = set(list_b)
    result = []
    for item in list_a:
        if item in set_b and item not in result:
            result.append(item)
    return result


if __name__ == "__main__":
    a = [1, 2, 3, 4, 5]
    b = [3, 4, 5, 6, 7]
    print("List A:", a)
    print("List B:", b)
    print("Common elements:", common_elements(a, b))
