# Assignment 13: Functions & Flexible Arguments in Python

## Created Files
- `q1_to_q3_parameters_and_keywords.py` — Basic parameterized function, default parameters, and keyword arguments in different orders.
- `q4_q5_args_and_kwargs.py` — Variable positional arguments (`*args`) and variable keyword arguments (`**kwargs`).
- `q6_q7_flexible_and_advanced.py` — Type-flexible input handler and an advanced checkout calculator combining default args, `*args`, and `**kwargs`.
- `q8_to_q10_lambda_map_filter.py` — `lambda` expressions, `map()`, and `filter()`.

## Answers & Key Concepts

1. **Function with Parameters**: `add_numbers(a, b)` returns `a + b`.
2. **Default Parameters**: `greet(name, message="Hello")` falls back to `"Hello"` when `message` is omitted.
3. **Keyword Arguments**: Passing `name=...`, `age=...`, `city=...` allows arguments in any order.
4. **`*args`**: Collects any number of positional arguments into a tuple.
5. **`**kwargs`**: Collects any number of keyword arguments into a dictionary.
6. **Flexible Function**: Checks `isinstance(value, (int, float))` (excluding `bool`) vs `isinstance(value, str)` to square numbers or uppercase strings.
7. **Advanced Function**: Demonstrates parameter ordering `(default_arg, *args, **kwargs)` in `calculate_total`.
8. **Lambda Functions**: Anonymous single-expression functions (`lambda x, y: x + y` and `lambda x: x ** 2`).
9. **`map()`**: Applies a transformation function to every element of an iterable.
10. **`filter()`**: Keeps only elements for which the predicate returns `True`.
