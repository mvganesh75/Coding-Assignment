"use strict";

// Declared variable works normally
let declaredVar = "I am properly declared";
console.log(declaredVar);

// Undeclared variable throws ReferenceError in strict mode
try {
  undeclaredVar = "This will fail in strict mode";
} catch (error) {
  console.error("Strict mode error caught:", error.name + ":", error.message);
}
