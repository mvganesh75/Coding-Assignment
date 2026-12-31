// Variable hoisting: initialization before declaration
x = 42;
console.log("Value of x before declaration line:", x);

var x; // Declaration is hoisted to the top of the scope

// Note: 'let' and 'const' are hoisted too, but remain in the Temporal Dead Zone (TDZ)
// until their declaration line, so accessing them before declaration throws ReferenceError.
