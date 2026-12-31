# 11. this and super

This folder contains the Java solutions for **Assessment 11: this and super**.

## Questions & Answers

1. **Print the fields/instance members of the current class using `this` and without using object.**
   - File: [Task1_ThisFields.java](Task1_ThisFields.java)
   - Inside an instance method `printFields()`, `this.id` and `this.name` access the current instance's fields directly without creating a new object inside the method.

2. **Print the fields/instance members of the parent class using `super`.**
   - File: [Task2_SuperFields.java](Task2_SuperFields.java)

3. **Call constructor of the current class using `this()`.**
   - File: [Task3_ThisConstructor.java](Task3_ThisConstructor.java)

4. **Call argument constructor of current class using `this()`.**
   - File: [Task4_ThisArgConstructor.java](Task4_ThisArgConstructor.java)

5. **Call constructor of the parent class using `super()`.**
   - File: [Task5_SuperConstructor.java](Task5_SuperConstructor.java)

6. **Use `this()` and `super()` in methods not in constructors.**
   - File: [Task6_ThisSuperInMethods.java](Task6_ThisSuperInMethods.java)
   - **Concept Note:** In Java, `this()` and `super()` constructor calls are **only permitted as the first statement inside a constructor**. Using `this()` or `super()` inside a regular method is a compile-time error (shown in comments). Inside methods, `this.member` and `super.member` are used to refer to current-class and parent-class members/methods.

## How to Compile and Run

```bash
javac *.java
java Task1_ThisFields
java Task2_SuperFields
java Task3_ThisConstructor
java Task4_ThisArgConstructor
java Task5_SuperConstructor
java Task6_ThisSuperInMethods
```
