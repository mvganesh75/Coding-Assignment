# 9. Abstract Class

This folder contains the Java solutions for **Assessment 9: Abstract Class**.

## Questions & Answers

1. **Create an abstract class with abstract and non-abstract methods.**
   - File: [Task1_AbstractClass.java](Task1_AbstractClass.java)
   - Demonstrates `abstract class Animal` containing an abstract method `makeSound()` and a concrete method `sleep()`, implemented by `Dog`.

2. **Create a sub class for an abstract class. Create an object in the child class for the abstract class and access the non-abstract methods.**
   - File: [Task2_ChildAccessNonAbstract.java](Task2_ChildAccessNonAbstract.java)
   - **Concept Note:** In Java, an abstract class cannot be instantiated directly (`new Vehicle()` causes a compile-time error). Instead, we create an instance of the child class held by an abstract class reference (`Vehicle vehicleObj = new Task2_ChildAccessNonAbstract();`) and call `vehicleObj.fuelType()`.

3. **Create an instance for the child class in child class and call abstract methods.**
   - File: [Task3_CallAbstractMethod.java](Task3_CallAbstractMethod.java)
   - Instantiates `Task3_CallAbstractMethod` inside its `main` method and calls the overridden `draw()` method.

4. **Create an instance for the child class in child class and call non-abstract methods.**
   - File: [Task4_CallNonAbstractMethod.java](Task4_CallNonAbstractMethod.java)
   - Instantiates `Task4_CallNonAbstractMethod` inside its `main` method and calls the inherited non-abstract method `plugIn()`.

## How to Compile and Run

```bash
javac *.java
java Task1_AbstractClass
java Task2_ChildAccessNonAbstract
java Task3_CallAbstractMethod
java Task4_CallNonAbstractMethod
```
