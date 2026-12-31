# 2. JavaScript Access and Properties

## Files Created
1. [this_disappear.html](file:///c:/Users/mvgan/OneDrive/Desktop/Jala%20assisment/Answers/Front-End/2.%20JavaScript%20Access%20and%20Properties/this_disappear.html) — Uses the `this` keyword to hide the clicked button (`style.display = "none"`).
2. [call_and_apply.js](file:///c:/Users/mvgan/OneDrive/Desktop/Jala%20assisment/Answers/Front-End/2.%20JavaScript%20Access%20and%20Properties/call_and_apply.js) — Invokes a function using `call()` and `apply()` and demonstrates their difference.
3. [counter.html](file:///c:/Users/mvgan/OneDrive/Desktop/Jala%20assisment/Answers/Front-End/2.%20JavaScript%20Access%20and%20Properties/counter.html) — Counter UI that increments on every click of the "Count" button.
4. [counter_getter_setter.js](file:///c:/Users/mvgan/OneDrive/Desktop/Jala%20assisment/Answers/Front-End/2.%20JavaScript%20Access%20and%20Properties/counter_getter_setter.js) — Counter object implemented with `get` and `set` accessor properties.
5. [prototype_properties.js](file:///c:/Users/mvgan/OneDrive/Desktop/Jala%20assisment/Answers/Front-End/2.%20JavaScript%20Access%20and%20Properties/prototype_properties.js) — Adds `company` property and `getFullName()` method to `Employee.prototype`.

---

## Conceptual & "Things to know" Answers

### Difference between `call()` and `apply()`
Both `call()` and `apply()` invoke a function immediately with a specified `this` value:
- **`fn.call(thisArg, arg1, arg2, ...)`**: Arguments are passed individually as comma-separated values.
- **`fn.apply(thisArg, [arg1, arg2, ...])`**: Arguments are passed together as an array (or array-like object).

### 1. Know keywords and existing functions of JavaScript?
- **Reserved Keywords**: `var`, `let`, `const`, `function`, `return`, `if`, `else`, `switch`, `case`, `for`, `while`, `do`, `break`, `continue`, `try`, `catch`, `finally`, `throw`, `this`, `new`, `class`, `extends`, `super`, `import`, `export`, `typeof`, `instanceof`, `in`, `delete`, `void`, `async`, `await`, `yield`.
- **Common Built-in Global / Standard Functions & Methods**:
  - Global: `parseInt()`, `parseFloat()`, `isNaN()`, `isFinite()`, `encodeURI()`, `decodeURI()`, `setTimeout()`, `setInterval()`.
  - `Object`: `Object.keys()`, `Object.values()`, `Object.entries()`, `Object.assign()`, `Object.create()`.
  - `Array`: `push()`, `pop()`, `shift()`, `unshift()`, `map()`, `filter()`, `reduce()`, `forEach()`, `find()`, `sort()`, `slice()`, `splice()`.
  - `String`: `trim()`, `split()`, `slice()`, `replace()`, `includes()`, `toUpperCase()`, `toLowerCase()`.
  - `Math` & `JSON`: `Math.max()`, `Math.min()`, `Math.random()`, `Math.round()`, `JSON.stringify()`, `JSON.parse()`.
