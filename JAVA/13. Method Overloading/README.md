# 13. Method Overloading

This folder contains the Java solutions for **Assessment 13: Method Overloading**.

## Questions & Answers

1. **Write two methods with the same name but different number of parameters of same type and call the methods from main method.**
   - File: [Task1_DiffNumParamsSameType.java](Task1_DiffNumParamsSameType.java)

2. **Write two methods with the same name but different number of parameters of different data type and call the methods from main method.**
   - File: [Task2_DiffNumParamsDiffType.java](Task2_DiffNumParamsDiffType.java)

3. **Write two methods with the same name and same number of parameters of same type and call from main method.**
   - File: [Task3_SameParamsSameType.java](Task3_SameParamsSameType.java)
   - **Concept Note:** Not allowed in Java within the same class. Two methods with identical name, parameter count, and parameter types produce a compile-time error (`method ... is already defined`). The duplicate method is documented in comments.

4. **Write two methods with the same name and same number of parameters of different type and call from main method.**
   - File: [Task4_SameNumParamsDiffType.java](Task4_SameNumParamsDiffType.java)

5. **Write two methods with the same name, number of parameters and data type but different return type.**
   - File: [Task5_DifferentReturnType.java](Task5_DifferentReturnType.java)
   - **Concept Note:** Not allowed in Java. Return type is **not** part of the method signature for overloading; changing only the return type causes a compile-time error (`method ... is already defined`). The conflicting method is documented in comments.

## How to Compile and Run

```bash
javac *.java
java Task1_DiffNumParamsSameType
java Task2_DiffNumParamsDiffType
java Task3_SameParamsSameType
java Task4_SameNumParamsDiffType
java Task5_DifferentReturnType
```
