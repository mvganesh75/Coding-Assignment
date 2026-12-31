# 12. Constructors

This folder contains the Java solutions for **Assessment 12: Constructors**.

## Questions & Answers

1. **Write a class with a default constructor, one argument constructor and two argument constructors. Instantiate the class to call all the constructors of that class from a main class.**
   - File: [Task1_MultipleConstructors.java](Task1_MultipleConstructors.java)

2. **Call the constructors (both default and argument constructors) of super class from a child class.**
   - File: [Task2_SuperClassConstructors.java](Task2_SuperClassConstructors.java)

3. **Apply `private`, `public`, `protected` and default access modifiers to the constructor.**
   - File: [Task3_ConstructorAccessModifiers.java](Task3_ConstructorAccessModifiers.java)

4. **Write constructors with return type `int` and `String`.**
   - File: [Task4_ConstructorReturnType.java](Task4_ConstructorReturnType.java)
   - **Concept Note:** Java constructors **do not have a return type** (not even `void`). Adding `int` or `String` before the class name turns it into a **regular method** with the same name as the class, not a constructor.

5. **Try to call the constructor multiple times with the same object.**
   - File: [Task5_MultipleCallsSameObject.java](Task5_MultipleCallsSameObject.java)
   - **Concept Note:** A constructor can only be invoked once per object creation via `new`. Calling `obj.ClassName()` on an existing object is a compile-time error (shown in comments). Constructor chaining (`this(...)`) runs multiple constructors during a single `new` instantiation, while `obj = new ClassName(...)` creates a brand-new object.

## How to Compile and Run

```bash
javac *.java
java Task1_MultipleConstructors
java Task2_SuperClassConstructors
java Task3_ConstructorAccessModifiers
java Task4_ConstructorReturnType
java Task5_MultipleCallsSameObject
```
