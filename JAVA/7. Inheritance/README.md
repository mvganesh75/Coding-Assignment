# 7. Inheritance

## Answers and Implementation

- [A.java](./A.java): Superclass `A` with `methodA1()`, `methodA2()`, overridden `display()`, and field `role`.
- [B.java](./B.java): Subclass `B extends A` with `methodB1()`, `methodB2()`, overridden `display()`, and field `role`.
- [C.java](./C.java): Subclass `C extends B` with `methodC1()`, `methodC2()`, overridden `display()`, and field `role`.
- [InheritanceDemo.java](./InheritanceDemo.java): Main class demonstrating:
  1. Calling all methods on `A`, `B`, and `C` objects.
  2. Calling the overridden `display()` method using superclass `A` references pointing to `B` and `C` objects (Runtime Polymorphism / Dynamic Method Dispatch).
  3. Accessing `role` data members via `A` references pointing to `B` and `C` objects.

### Key Concept: Methods vs. Data Members in Runtime Polymorphism
- **Methods** are resolved at **runtime** based on the actual object type (`refB.display()` invokes `B.display()`, `refC.display()` invokes `C.display()`).
- **Data members (fields)** are **not** polymorphic in Java; they are resolved at **compile time** based on the reference type (`refB.role` and `refC.role` both print `A`'s `role`).

## How to Compile and Run
```bash
javac *.java
java InheritanceDemo
```
