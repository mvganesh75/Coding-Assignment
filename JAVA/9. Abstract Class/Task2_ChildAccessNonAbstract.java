/**
 * 9. Abstract Class - Task 2
 * Create a sub class for an abstract class. Create an object in the child class
 * for the abstract class and access the non-abstract methods.
 *
 * Note: An abstract class cannot be instantiated directly using `new AbstractParent()`.
 * Instead, we create an object of the child class referenced by the abstract parent type
 * (upcasting), or an anonymous subclass, and access the non-abstract methods.
 */
abstract class Vehicle {
    abstract void start();

    void fuelType() {
        System.out.println("Non-abstract method: Vehicles use fuel or electricity.");
    }
}

public class Task2_ChildAccessNonAbstract extends Vehicle {
    @Override
    void start() {
        System.out.println("Car starts with a key or button.");
    }

    public static void main(String[] args) {
        // Creating an object in the child class using the abstract class reference
        Vehicle vehicleObj = new Task2_ChildAccessNonAbstract();
        vehicleObj.fuelType();

        // Direct instantiation like `new Vehicle();` causes a compile-time error:
        // "Vehicle is abstract; cannot be instantiated"
    }
}
