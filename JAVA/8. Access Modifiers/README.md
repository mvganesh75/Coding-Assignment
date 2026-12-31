# 8. Access Modifiers

## Answers to Questions

### 1. `private` Access Modifier
- **Behavior**: Accessible **only within the same class**. Subclasses (even in the same file/package) cannot access `private` fields or methods directly.
- **Implementation**: [Q1_PrivateAccess.java](./Q1_PrivateAccess.java)

### 2. Default (Package-Private) Access Modifier
- **Behavior**: Accessible within the **same class** and **other classes in the same package**. Not accessible from outside the package.
- **Implementation**:
  - [pkg1/DefaultAccessDemo.java](./pkg1/DefaultAccessDemo.java)
  - [pkg1/SamePackageDefaultTest.java](./pkg1/SamePackageDefaultTest.java)

### 3. `protected` Access Modifier
- **Behavior**: Accessible within the **same package** (any class) and from **subclasses in different packages** (via inheritance). **Not** accessible from non-subclass classes in a different package.
- **Implementation**:
  - [pkg1/ProtectedBase.java](./pkg1/ProtectedBase.java)
  - [pkg1/SamePackageProtectedTest.java](./pkg1/SamePackageProtectedTest.java)
  - [pkg2/DifferentPackageChild.java](./pkg2/DifferentPackageChild.java)
  - [pkg2/DifferentPackageNonChild.java](./pkg2/DifferentPackageNonChild.java)

### 4. `public` Access Modifier
- **Behavior**: Accessible from **anywhere** (same class, same package, different package).
- **Implementation**:
  - [pkg1/PublicBase.java](./pkg1/PublicBase.java)
  - [pkg1/SamePackagePublicTest.java](./pkg1/SamePackagePublicTest.java)
  - [pkg2/DifferentPackagePublicTest.java](./pkg2/DifferentPackagePublicTest.java)

## How to Compile and Run
From inside `8. Access Modifiers/`:
```bash
javac Q1_PrivateAccess.java pkg1/*.java pkg2/*.java
java Q1_PrivateAccess
java pkg1.SamePackageDefaultTest
java pkg1.SamePackageProtectedTest
java pkg2.DifferentPackageChild
java pkg2.DifferentPackageNonChild
java pkg1.SamePackagePublicTest
java pkg2.DifferentPackagePublicTest
```
