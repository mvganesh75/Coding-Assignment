# 3. AngularJS JSON

## Files Created
1. [employees.json](file:///c:/Users/mvgan/OneDrive/Desktop/Jala%20assisment/Answers/Front-End/3.%20AngularJS%20JSON/employees.json) & [json_table.html](file:///c:/Users/mvgan/OneDrive/Desktop/Jala%20assisment/Answers/Front-End/3.%20AngularJS%20JSON/json_table.html) — Loads employee data from `employees.json` via `$http.get()`, sorts with `orderBy` and filters with `filter`, and styles/labels rows using `$index`, `$odd`, and `$even` (with an inline fallback if opened via `file://`).
2. [select_options_vs_repeat.html](file:///c:/Users/mvgan/OneDrive/Desktop/Jala%20assisment/Answers/Front-End/3.%20AngularJS%20JSON/select_options_vs_repeat.html) — Compares `ng-options` and `ng-repeat` inside `<select>` elements.

---

## Conceptual & "Things to know" Answers

### Difference between `ng-options` and `ng-repeat`
| Feature | `ng-options` | `ng-repeat` |
| :--- | :--- | :--- |
| **Model Binding** | Can bind full JavaScript objects (not just strings) | Always binds string values from the `<option value="...">` attribute |
| **Performance** | Faster and more memory-efficient (no child scope per option) | Creates a new child scope for every `<option>` |
| **Intended Use** | Specifically designed for `<select>` dropdowns | General-purpose list repeater for any HTML element |

### 1. Understand the concept of JSON?
**JSON (JavaScript Object Notation)** is a lightweight, text-based, language-independent data-interchange format. It represents data as key-value pairs (`{ "key": "value" }`) and ordered lists (`[1, 2, 3]`). Keys must be double-quoted strings, and values can be strings, numbers, booleans, `null`, arrays, or nested objects. In JavaScript, `JSON.parse()` converts a JSON string into an object, and `JSON.stringify()` converts an object into a JSON string.
