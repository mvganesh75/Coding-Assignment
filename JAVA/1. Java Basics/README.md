# 1. JAVA Basics

## Answers to Questions

### 1. How to create a class, object, method and its signature
- **Class**: Declared using the `class` keyword: `public class ClassName { ... }`.
- **Object**: Instantiated using the `new` keyword: `ClassName obj = new ClassName();`.
- **Method**: Defined inside a class with a return type, name, parameter list, and body.
- **Method Signature**: Consists of the **method name** and the **parameter list** (number, type, and order of parameters), e.g., `displayMessage(String)`. Note that return type and access modifiers are part of the method declaration, not the signature itself.
- **Implementation**: [Q1_ClassObjectMethod.java](./Q1_ClassObjectMethod.java)

### 2. Write a program to print your name
- **Implementation**: [Q2_PrintName.java](./Q2_PrintName.java)

### 3. Write a program for a Single line comment, multi-line and documentation comments
- Single-line: `// comment`
- Multi-line: `/* comment */`
- Documentation: `/** comment */` (used by `javadoc`)
- **Implementation**: [Q3_Comments.java](./Q3_Comments.java)

### 4. Define variables for different Data Types `int`, `boolean`, `char`, `float`, `double` and print on the Console
- **Implementation**: [Q4_DataTypes.java](./Q4_DataTypes.java)

### 5. Define the local and Global variables with the same name and print both variables and understand the scope of the variables
- Local variables shadow instance/class variables with the same name inside the method. Use `this.varName` (for instance variables) or `ClassName.varName` (for static variables) to access the outer scope variable.
- **Implementation**: [Q5_VariableScope.java](./Q5_VariableScope.java)

### 6. Write a function to print your name and call the function from main method
- **Implementation**: [Q6_PrintNameFunction.java](./Q6_PrintNameFunction.java)

## How to Compile and Run
```bash
javac *.java
java Q1_ClassObjectMethod
java Q2_PrintName
java Q3_Comments
java Q4_DataTypes
java Q5_VariableScope
java Q6_PrintNameFunction
```
