# 3. JavaScript Events

## Files Created
1. [date_time_event.html](file:///c:/Users/mvgan/OneDrive/Desktop/Jala%20assisment/Answers/Front-End/3.%20JavaScript%20Events/date_time_event.html) — Attaches a `click` event listener via `addEventListener()` to display the current date and time.
2. [form_validation.html](file:///c:/Users/mvgan/OneDrive/Desktop/Jala%20assisment/Answers/Front-End/3.%20JavaScript%20Events/form_validation.html) — Validates that the text box is not empty when the form is submitted.
3. [console_debugging.js](file:///c:/Users/mvgan/OneDrive/Desktop/Jala%20assisment/Answers/Front-End/3.%20JavaScript%20Events/console_debugging.js) — Demonstrates using `console.log()` to inspect inputs, intermediate calculations, and return values.
4. [cookies.html](file:///c:/Users/mvgan/OneDrive/Desktop/Jala%20assisment/Answers/Front-End/3.%20JavaScript%20Events/cookies.html) — Implements `setCookie()`, `getCookie()`, and `checkCookie()` in a single program.
5. [json_dot_notation.js](file:///c:/Users/mvgan/OneDrive/Desktop/Jala%20assisment/Answers/Front-End/3.%20JavaScript%20Events/json_dot_notation.js) — Parses a JSON string with `JSON.parse()` and accesses nested properties using dot notation.

---

## Conceptual & "Things to know" Answers

### 1. Debugging in JavaScript
Debugging is the process of finding and fixing errors in code. Common JavaScript debugging techniques include:
- **`console` methods**: `console.log()`, `console.warn()`, `console.error()`, `console.table()` to trace execution and inspect values.
- **`debugger;` statement**: Pauses execution at that line when browser DevTools are open.
- **Browser DevTools (Sources tab) / IDE Debuggers**: Set breakpoints, step over/into functions, inspect the call stack, and watch variables.

### 2. What are Cookies?
Cookies are small key-value text data (typically up to ~4 KB) stored by the web browser on the user's device for a specific domain. They are commonly used for session management (keeping users logged in), personalization (theme/language preferences), and tracking, and can be read/written in JavaScript via `document.cookie` (unless marked `HttpOnly`).
