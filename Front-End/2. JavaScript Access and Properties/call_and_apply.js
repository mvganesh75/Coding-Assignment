function introduce(city, role) {
  console.log(`Hi, I am ${this.name} from ${city}, working as a ${role}.`);
}

const person1 = { name: "Ananya" };
const person2 = { name: "Rohan" };

// call() accepts arguments individually (comma-separated)
introduce.call(person1, "Bengaluru", "Frontend Developer");

// apply() accepts arguments as an array
introduce.apply(person2, ["Pune", "Full Stack Engineer"]);

/*
  Difference between call() and apply():
  - Both invoke a function immediately with a specified `this` context.
  - call(thisArg, arg1, arg2, ...) takes arguments individually.
  - apply(thisArg, [arg1, arg2, ...]) takes arguments as an array (or array-like object).
*/
