# 1. JavaScript Basics

## Files Created
1. [comments.js](file:///c:/Users/mvgan/OneDrive/Desktop/Jala%20assisment/Answers/Front-End/1.%20JavaScript%20Basics/comments.js) — Demonstrates single-line (`//`) and multi-line (`/* ... */`) comments.
2. [sort_fruits.html](file:///c:/Users/mvgan/OneDrive/Desktop/Jala%20assisment/Answers/Front-End/1.%20JavaScript%20Basics/sort_fruits.html) — Displays an array of fruits and sorts them in descending order on button click.
3. [for_in_loop.js](file:///c:/Users/mvgan/OneDrive/Desktop/Jala%20assisment/Answers/Front-End/1.%20JavaScript%20Basics/for_in_loop.js) — Demonstrates `for...in` loop over object properties and array indices.
4. [person_object.js](file:///c:/Users/mvgan/OneDrive/Desktop/Jala%20assisment/Answers/Front-End/1.%20JavaScript%20Basics/person_object.js) — Creates a `person` object with `firstname` and `lastname` and accesses them using dot notation (`person.firstname`) and bracket notation (`person["firstname"]`).
5. [hoisting.js](file:///c:/Users/mvgan/OneDrive/Desktop/Jala%20assisment/Answers/Front-End/1.%20JavaScript%20Basics/hoisting.js) — Demonstrates variable hoisting with `var` (assigning a value before the `var` declaration).
6. [strict_mode.js](file:///c:/Users/mvgan/OneDrive/Desktop/Jala%20assisment/Answers/Front-End/1.%20JavaScript%20Basics/strict_mode.js) — Enables `"use strict";` and shows why assigning to an undeclared variable throws a `ReferenceError` (instead of silently creating a global variable).

---

## Conceptual & "Things to know" Answers

### Why does an undeclared variable cause an error in strict mode?
In non-strict (sloppy) JavaScript, assigning to an undeclared identifier silently creates a property on the global object (`window` in browsers, `global` in Node.js), which leads to hard-to-find bugs and accidental global state pollution. Enabling `"use strict";` turns such accidental global assignments into a `ReferenceError`.

### 1. How JavaScript differs from Java?
| Feature | JavaScript | Java |
| :--- | :--- | :--- |
| **Execution** | Interpreted / JIT-compiled in browsers and Node.js | Compiled to bytecode and run on the JVM |
| **Typing** | Dynamically typed (types checked at runtime) | Statically typed (types checked at compile time) |
| **OOP Model** | Prototype-based inheritance (with `class` syntactic sugar) | Class-based inheritance |
| **Concurrency** | Single-threaded event loop with async callbacks/Promises | Multi-threaded (`Thread`, `ExecutorService`) |
| **Primary Use** | Front-end web interactivity, Node.js servers | Enterprise backends, Android apps, desktop systems |
