# 5. AngularJS Elements and Validations

## Files Created
1. [form_elements.html](file:///c:/Users/mvgan/OneDrive/Desktop/Jala%20assisment/Answers/Front-End/5.%20AngularJS%20Elements%20and%20Validations/form_elements.html) — Demonstrates textbox, selectbox (`ng-options`), checkbox, and radio buttons bound with `ng-model`.
2. [form_validation.html](file:///c:/Users/mvgan/OneDrive/Desktop/Jala%20assisment/Answers/Front-End/5.%20AngularJS%20Elements%20and%20Validations/form_validation.html) — Validates a form using `required`, `email`, and a custom validation directive (`mustContainJala`) via `ngModel.$validators`.
3. [animations.html](file:///c:/Users/mvgan/OneDrive/Desktop/Jala%20assisment/Answers/Front-End/5.%20AngularJS%20Elements%20and%20Validations/animations.html) — Applies CSS transition animations to `ng-show` and `ng-hide` using the `ngAnimate` module.
4. [routing.html](file:///c:/Users/mvgan/OneDrive/Desktop/Jala%20assisment/Answers/Front-End/5.%20AngularJS%20Elements%20and%20Validations/routing.html) — Implements SPA routing using `ngRoute`, `$routeProvider`, `.when()`, `.otherwise()`, and `ng-view`.

---

## Conceptual & "Things to know" Answers

### Understand Animations and Routing
- **Animations (`ngAnimate`)**: AngularJS does not animate elements directly; instead, the `ngAnimate` module automatically adds and removes CSS hook classes (such as `.ng-hide-add`, `.ng-hide-remove`, `.ng-enter`, `.ng-leave`) during directive lifecycle events (`ng-show`, `ng-hide`, `ng-repeat`, `ng-view`). You define CSS transitions or keyframe animations on those classes.
- **Routing (`ngRoute`)**: Enables Single Page Applications (SPAs) by mapping URL hash paths to views and controllers without full page reloads. `$routeProvider` defines routes with `.when(path, routeConfig)`, `.otherwise()` provides a fallback route when no defined route matches, and `<div ng-view></div>` acts as the container where the active route's template is rendered.
