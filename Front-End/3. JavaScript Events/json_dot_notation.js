const jsonString = `{
  "student": {
    "id": 101,
    "name": "Meera Nair",
    "course": "JavaScript & AngularJS",
    "address": {
      "city": "Chennai",
      "state": "Tamil Nadu"
    }
  }
}`;

// Parse JSON string into a JavaScript object
const data = JSON.parse(jsonString);

// Access properties using dot notation
console.log("ID:", data.student.id);
console.log("Name:", data.student.name);
console.log("Course:", data.student.course);
console.log("City:", data.student.address.city);
console.log("State:", data.student.address.state);
