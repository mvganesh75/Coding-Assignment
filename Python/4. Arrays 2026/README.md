# Assignment 4: Lists (Arrays) in Python

## Overview & Conceptual Notes

- **Python Lists**: Python uses dynamic `list` objects instead of fixed-size primitive arrays. Lists are ordered, mutable, and support indexing, slicing (`[::-1]`), and methods like `insert()`, `copy()`, and `in` membership checks.
- **Deduplication & Preserving Order**: `dict.fromkeys(items)` or tracking a `seen` `set` preserves insertion order while removing duplicates in $O(n)$ time.
- **Custom Sorting**: Without `sort()` or `sorted()`, comparison sorts such as Bubble Sort can sort a list in-place or on a copy.

## Files Created

| Question | Description | File |
| --- | --- | --- |
| 1 | Sum of elements | [q01_sum_of_elements.py](q01_sum_of_elements.py) |
| 2 | Average of elements | [q02_average_of_elements.py](q02_average_of_elements.py) |
| 3 | Find index of an element | [q03_find_index.py](q03_find_index.py) |
| 4 | Check element presence | [q04_check_presence.py](q04_check_presence.py) |
| 5 | Remove an element | [q05_remove_element.py](q05_remove_element.py) |
| 6 | Copy a list | [q06_copy_list.py](q06_copy_list.py) |
| 7 | Insert element at position | [q07_insert_element.py](q07_insert_element.py) |
| 8 | Find minimum and maximum | [q08_min_and_max.py](q08_min_and_max.py) |
| 9 | Reverse a list | [q09_reverse_list.py](q09_reverse_list.py) |
| 10 | Find duplicate elements | [q10_find_duplicates.py](q10_find_duplicates.py) |
| 11 | Count even and odd numbers | [q11_count_even_odd.py](q11_count_even_odd.py) |
| 12 | Common elements between two lists | [q12_common_elements.py](q12_common_elements.py) |
| 13 | Remove duplicates | [q13_remove_duplicates.py](q13_remove_duplicates.py) |
| 14 | Second largest element | [q14_second_largest.py](q14_second_largest.py) |
| 15 | Difference between max and min | [q15_diff_max_min.py](q15_diff_max_min.py) |
| 16 | Check for specific elements (`12` and `23`) | [q16_contains_12_and_23.py](q16_contains_12_and_23.py) |
| 17 | Unique elements only | [q17_unique_elements.py](q17_unique_elements.py) |
| 18 | Frequency count | [q18_frequency_count.py](q18_frequency_count.py) |
| 19 | List sorting without built-in functions | [q19_sort_without_builtin.py](q19_sort_without_builtin.py) |
| 20 | Merge two lists without duplicates | [q20_merge_without_duplicates.py](q20_merge_without_duplicates.py) |
