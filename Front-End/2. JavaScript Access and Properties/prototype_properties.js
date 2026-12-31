function Employee(firstName, lastName) {
  this.firstName = firstName;
  this.lastName = lastName;
}

// Adding properties and methods to the existing constructor via prototype
Employee.prototype.company = "JALA Academy";
Employee.prototype.getFullName = function () {
  return `${this.firstName} ${this.lastName}`;
};

const emp1 = new Employee("Priya", "Sharma");
const emp2 = new Employee("Vikram", "Nair");

console.log(emp1.getFullName(), "-", emp1.company);
console.log(emp2.getFullName(), "-", emp2.company);
