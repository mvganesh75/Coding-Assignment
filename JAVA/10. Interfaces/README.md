# 10. Interfaces

This folder contains the Java solutions for **Assessment 10: Interfaces**.

## Questions & Answers

1. **Create an interface with only one method and implement it in a class. Call the method implemented.**
   - File: [Task1_SingleMethodInterface.java](Task1_SingleMethodInterface.java)

2. **Create an interface with two methods, but implement only one in a class. Call the method implemented.**
   - File: [Task2_PartialImplementation.java](Task2_PartialImplementation.java)
   - **Concept Note:** A class implementing only a subset of an interface's abstract methods must be declared `abstract`. A concrete subclass completes the remaining method so an instance can be created to call the implemented method.

3. **Use Interface instances to call the implemented method in the implemented class.**
   - File: [Task3_InterfaceReference.java](Task3_InterfaceReference.java)
   - Uses `Printable docRef = new Document();` to invoke `docRef.print()`.

4. **Create two interfaces with one method each. Implement these two interfaces in one class.**
   - File: [Task4_MultipleInterfaces.java](Task4_MultipleInterfaces.java)

5. **Create two interfaces with the same method (same signature) in both the interfaces. Implement these two interfaces in one class. Call the method.**
   - File: [Task5_SameMethodTwoInterfaces.java](Task5_SameMethodTwoInterfaces.java)
   - A single implementation of `display()` in `DemoImpl` satisfies both `InterfaceA` and `InterfaceB`.

6. **Create an interface with a default method and implement it in a class. Do not provide implementation to the default method and call the method.**
   - File: [Task6_DefaultMethod.java](Task6_DefaultMethod.java)

7. **Create an interface and inherit it from the other interface.**
   - File: [Task7_InterfaceInheritance.java](Task7_InterfaceInheritance.java)

8. **Create a PUBLIC interface with fields and methods, fields should have values assigned. Implement this interface to some class and print the values of the interface fields and call the interface methods.**
   - Files: [PublicSampleInterface.java](PublicSampleInterface.java), [Task8_PublicInterface.java](Task8_PublicInterface.java)

9. **Create a PRIVATE or PROTECTED interface and print the values as above scenario.**
   - File: [Task9_PrivateProtectedInterface.java](Task9_PrivateProtectedInterface.java)
   - **Concept Note:** Top-level interfaces cannot be `private` or `protected` in Java, but **nested interfaces** inside a class can be declared `private` or `protected`.

10. **Create an interface with private, public and protected fields.**
    - File: [Task10_InterfaceFieldModifiers.java](Task10_InterfaceFieldModifiers.java)
    - **Concept Note:** All fields in a Java interface are implicitly `public static final`. Declaring `private` or `protected` fields in an interface is a compile-time error (shown in comments).

11. **Create an interface with static final variable.**
    - File: [Task11_StaticFinalField.java](Task11_StaticFinalField.java)

## How to Compile and Run

```bash
javac *.java
java Task1_SingleMethodInterface
java Task2_PartialImplementation
java Task3_InterfaceReference
java Task4_MultipleInterfaces
java Task5_SameMethodTwoInterfaces
java Task6_DefaultMethod
java Task7_InterfaceInheritance
java Task8_PublicInterface
java Task9_PrivateProtectedInterface
java Task10_InterfaceFieldModifiers
java Task11_StaticFinalField
```
