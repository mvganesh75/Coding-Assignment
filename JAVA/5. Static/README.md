# 5. Static

## Answers to Questions

All 7 requirements are implemented in [StaticDemo.java](./StaticDemo.java):

1. **Class structure**: Contains 2 static variables (`staticCount`, `staticTitle`), 2 instance variables (`instanceId`, `instanceName`), 2 static methods (`staticMethodOne`, `staticMethodTwo`), 2 instance methods (`instanceMethodOne`, `instanceMethodTwo`), and `main`.
2. **Print instance variables in static methods**: Static methods do not have a `this` reference, so an object instance (`StaticDemo obj`) is passed to access `obj.instanceId` and `obj.instanceName`.
3. **Print static variables in instance methods**: Instance methods can access `staticCount` and `staticTitle` directly.
4. **Call instance methods in static methods**: Called via an object reference (`obj.instanceMethodOne()`).
5. **Call static methods in instance methods**: Called directly (`staticMethodTwo()`).
6. **Print all static and instance variables in `main`**: Demonstrated in `main`.
7. **Call static and instance methods in `main`**: Demonstrated in `main`.

## How to Compile and Run
```bash
javac StaticDemo.java
java StaticDemo
```
