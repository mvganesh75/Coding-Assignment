const student = {
  name: "Aarav",
  course: "Full Stack",
  durationMonths: 6,
  city: "Hyderabad"
};

console.log("Iterating object properties using for...in:");
for (const key in student) {
  if (Object.prototype.hasOwnProperty.call(student, key)) {
    console.log(`${key}: ${student[key]}`);
  }
}

const colors = ["Red", "Green", "Blue"];
console.log("\nIterating array indices using for...in:");
for (const index in colors) {
  console.log(`Index ${index}: ${colors[index]}`);
}
