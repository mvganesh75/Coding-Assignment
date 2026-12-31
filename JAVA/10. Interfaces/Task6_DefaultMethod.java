/**
 * 10. Interfaces - Task 6
 * Create an interface with a default method and implement it in a class.
 * Do not provide implementation to the default method and call the method.
 */
public class Task6_DefaultMethod {
    interface VehicleInterface {
        default void honk() {
            System.out.println("Default method: Beep beep!");
        }
    }

    static class Bike implements VehicleInterface {
        // No override provided for honk(); inherits default implementation
    }

    public static void main(String[] args) {
        Bike bike = new Bike();
        bike.honk();
    }
}
