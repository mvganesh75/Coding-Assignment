# 2. AngularJS Filters

## Files Created
1. [filters_demo.html](file:///c:/Users/mvgan/OneDrive/Desktop/Jala%20assisment/Answers/Front-End/2.%20AngularJS%20Filters/filters_demo.html) — Applies built-in filters (`uppercase`, `lowercase`, `date`, `number`, `currency`) and a custom filter (`reverseText`).
2. [services_demo.html](file:///c:/Users/mvgan/OneDrive/Desktop/Jala%20assisment/Answers/Front-End/2.%20AngularJS%20Filters/services_demo.html) — Demonstrates built-in services (`$location`, `$timeout`, `$http`) and a custom service (`MathService`).
3. [http_methods.html](file:///c:/Users/mvgan/OneDrive/Desktop/Jala%20assisment/Answers/Front-End/2.%20AngularJS%20Filters/http_methods.html) — Demonstrates `$http.get()` and `$http.post()` and inspects response properties `.status`, `.data`, and `.config`.
4. [angular_api.html](file:///c:/Users/mvgan/OneDrive/Desktop/Jala%20assisment/Answers/Front-End/2.%20AngularJS%20Filters/angular_api.html) — Demonstrates `angular.lowercase()` and `angular.uppercase()` (with a safe fallback for AngularJS 1.8.2 since those two helpers were removed in 1.7.0).

---

## Conceptual & "Things to know" Answers

### 1. Understand the concepts of filters and API?
- **Filters in AngularJS**: Format the value of an expression for display to the user without mutating the underlying model data. They are applied in templates using the pipe (`|`) syntax (e.g., `{{ amount | currency }}`, `{{ items | orderBy:'name' }}`) or in JavaScript via `$filter`.
- **AngularJS Global API**: Helper functions exposed directly on the `angular` object for common tasks, such as `angular.copy()`, `angular.equals()`, `angular.forEach()`, `angular.isArray()`, `angular.fromJson()`, `angular.toJson()`, and (in 1.0–1.6) `angular.lowercase()` / `angular.uppercase()`.
