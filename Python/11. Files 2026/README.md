# Assignment 11: File Handling in Python

## Created Files
- `q1_read_file.py` — Reads and prints a `.txt` file using `'r'` mode.
- `q2_write_file.py` — Takes user input and writes/appends to a `.txt` file using `'w'` and `'a'` modes.
- `q3_stream_reading.py` — Compares `read()`, `readline()`, and `readlines()`.
- `q4_q5_seek_reading.py` — Uses `seek()` for random access and reading a fixed number of characters from a specific index.
- `q6_file_permissions.py` — Checks read/write permissions using `os.access()` (`os.R_OK`, `os.W_OK`).
- `q7_count_stats.py` — Counts lines, words, and characters in a file.
- `q8_copy_file.py` — Copies content from one file to another.
- `q9_append_timestamp.py` — Appends a log entry with the current date and time (`datetime.now()`).

## Answers & Key Comparisons

### `read()` vs `readline()` vs `readlines()` (Q3)
- `read()` reads the entire remaining file content as a **single string** (`str`).
- `readline()` reads **one line at a time** (including the trailing `\n`) as a `str`, advancing the file cursor on each call.
- `readlines()` reads all remaining lines and returns them as a **list of strings** (`list[str]`).

### `seek()` & Random Access (Q4–Q5)
- `file.seek(offset)` moves the file cursor to the given byte/character position (from the start of the file by default).
- `file.read(n)` reads up to `n` characters starting from the current cursor position.

### Checking Permissions (Q6)
- `os.access(path, os.R_OK)` returns `True` if the current process has read permission.
- `os.access(path, os.W_OK)` returns `True` if the current process has write permission.
