# Assignment 15: Dictionaries in Python

## Created Files
- `q1_dictionary_operations.py` — Covers Q1 through Q1.9: creating a 5-entry dictionary, adding, updating, accessing, iterating, printing keys/values, nested dictionaries, accessing nested values, and deleting with `del`, `popitem()`, and `pop()`.
- `q2_to_q6_advanced_dict.py` — Covers Q2 through Q6: key existence check (`in`), counting entries (`len()`), merging dictionaries (`|`), dictionary comprehension (`{n: n**2 ...}`), and reversing key-value pairs.

## Answers & Key Concepts

- **1–1.6 Basic Operations**:
  - Add/update: `students[id] = name`
  - Access: `students[id]` or `students.get(id)`
  - Keys/values/items: `.keys()`, `.values()`, `.items()`
- **1.7–1.8 Nested Dictionaries**: Store structured records (`{101: {"name": "Alice", "age": 22}}`) and access via chained keys (`nested[101]["name"]`).
- **1.9 Deleting Elements**:
  - `del d[key]` removes a specific key.
  - `d.popitem()` removes and returns the last inserted `(key, value)` pair.
  - `d.pop(key)` removes the specified key and returns its value.
- **2. Check Key Existence**: Use `key in d` (O(1) average lookup).
- **3. Count Entries**: Use `len(d)`.
- **4. Merge Two Dictionaries**: Use `d1 | d2` (Python 3.9+) or `{**d1, **d2}`.
- **5. Dictionary Comprehension**: `{n: n ** 2 for n in range(1, 6)}`.
- **6. Reverse Dictionary**: `{v: k for k, v in d.items()}` (assuming values are unique and hashable).
