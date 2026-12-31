# Assignment 6: Strings in Python

## Overview & Conceptual Notes

- **Immutability**: Python `str` objects are immutable; operations like `strip()`, `replace()`, `upper()`, and `lower()` return new strings rather than modifying the original.
- **`find()` vs. `index()`**: Both locate a substring, but `find()` returns `-1` when not found while `index()` raises a `ValueError`.
- **Lexicographical Comparison**: Operators `<` and `>` compare strings character by character using Unicode code points (`ord()`).
- **Regular Expressions (`re`)**: `re.match()` checks from the start of the string; `re.fullmatch()` requires the entire string to match the pattern.

## Files Created

| Question | Description | File |
| --- | --- | --- |
| 1 | Creating strings (`' '`, `" "`, `""" """`) | [q01_creating_strings.py](q01_creating_strings.py) |
| 2 | String concatenation (`+`) | [q02_string_concatenation.py](q02_string_concatenation.py) |
| 3 | Length of a string (`len()`) | [q03_string_length.py](q03_string_length.py) |
| 4 | Extract substring using slicing | [q04_extract_substring.py](q04_extract_substring.py) |
| 5 | Search in string (`find()` and `index()`) | [q05_search_in_string.py](q05_search_in_string.py) |
| 6 | Compare strings (`==`, `!=`) | [q06_compare_strings.py](q06_compare_strings.py) |
| 7 | `startswith()` and `endswith()` | [q07_startswith_endswith.py](q07_startswith_endswith.py) |
| 8 | Lexicographical comparison (`<`, `>`) | [q08_lexicographical_comparison.py](q08_lexicographical_comparison.py) |
| 9 | Trim whitespaces (`strip()`) | [q09_trim_whitespace.py](q09_trim_whitespace.py) |
| 10 | Replace characters/words (`replace()`) | [q10_replace_characters.py](q10_replace_characters.py) |
| 11 | Split a string (`split()`) | [q11_split_string.py](q11_split_string.py) |
| 12 | Convert integer to string (`str()`) | [q12_int_to_string.py](q12_int_to_string.py) |
| 13 | Uppercase and lowercase | [q13_upper_and_lower.py](q13_upper_and_lower.py) |
| 14 | Pattern matching using `re` | [q14_regex_matching.py](q14_regex_matching.py) |
| 15 | Count vowels and consonants | [q15_count_vowels_consonants.py](q15_count_vowels_consonants.py) |
| 16 | Reverse a string using slicing | [q16_reverse_string.py](q16_reverse_string.py) |
