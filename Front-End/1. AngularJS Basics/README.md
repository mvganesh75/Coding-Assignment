# 1. AngularJS Basics

## Files Created
1. [expressions_color.html](file:///c:/Users/mvgan/OneDrive/Desktop/Jala%20assisment/Answers/Front-End/1.%20AngularJS%20Basics/expressions_color.html) — Evaluates AngularJS expressions (`{{ }}`) and binds a text box's `background-color` dynamically via `ng-model`.
2. [app.js](file:///c:/Users/mvgan/OneDrive/Desktop/Jala%20assisment/Answers/Front-End/1.%20AngularJS%20Basics/app.js) & [module_directive_controller.html](file:///c:/Users/mvgan/OneDrive/Desktop/Jala%20assisment/Answers/Front-End/1.%20AngularJS%20Basics/module_directive_controller.html) — External JS file defining an AngularJS module (`myApp`), controller (`MainController`), and custom directive (`welcomeBanner`).
3. [directives_binding.html](file:///c:/Users/mvgan/OneDrive/Desktop/Jala%20assisment/Answers/Front-End/1.%20AngularJS%20Basics/directives_binding.html) — Demonstrates `ng-model`, `ng-init`, `ng-repeat`, and `ng-include` (using an inline `ng-template` so it works directly over `file://` as well as HTTP).
4. [scope_and_rootscope.html](file:///c:/Users/mvgan/OneDrive/Desktop/Jala%20assisment/Answers/Front-End/1.%20AngularJS%20Basics/scope_and_rootscope.html) — Demonstrates `$scope` (local to a controller) and `$rootScope` (shared across the entire AngularJS application).

---

## Conceptual & "Things to know" Answers

### What is a Scope?
In AngularJS, a **scope** (`$scope`) is the binding glue between the HTML view and the JavaScript controller. It is an object that holds model data and methods accessible in the view via expressions and directives.
- **`$scope`**: Created per controller/directive; forms a hierarchy where child scopes inherit from parent scopes.
- **`$rootScope`**: The top-most parent scope created for the `ng-app` element; properties attached to `$rootScope` are available throughout the entire application.

### 1. What are the benefits of AngularJS?
- **Two-Way Data Binding**: Automatically synchronizes data between the model and the view without manual DOM manipulation.
- **MVC / MVVM Architecture**: Separates application logic, data, and presentation cleanly.
- **Dependency Injection (DI)**: Built-in DI makes services, controllers, and directives modular and easy to test.
- **Reusable Directives & Templates**: Extends HTML with declarative attributes and custom components (`ng-repeat`, `ng-if`, custom directives).
- **SPA Support**: Built-in routing (`ngRoute`), form validation, and `$http` service for Single Page Applications.
