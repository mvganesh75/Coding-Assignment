/**
 * 11. this and super - Task 3
 * Call constructor of the current class using `this()`.
 */
public class Task3_ThisConstructor {
    Task3_ThisConstructor() {
        System.out.println("Default constructor of Task3_ThisConstructor called.");
    }

    Task3_ThisConstructor(String message) {
        this(); // Calls default constructor of the current class
        System.out.println("Parameterized constructor called with: " + message);
    }

    public static void main(String[] args) {
        new Task3_ThisConstructor("Hello");
    }
}
