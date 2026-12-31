/**
 * 11. this and super - Task 5
 * Call constructor of the parent class using `super()`.
 */
public class Task5_SuperConstructor {
    static class Base {
        Base() {
            System.out.println("Parent (Base) default constructor called.");
        }

        Base(String msg) {
            System.out.println("Parent (Base) argument constructor called: " + msg);
        }
    }

    static class Derived extends Base {
        Derived() {
            super(); // Calls Parent's default constructor
            System.out.println("Child (Derived) default constructor called.");
        }

        Derived(String msg) {
            super(msg); // Calls Parent's argument constructor
            System.out.println("Child (Derived) argument constructor called.");
        }
    }

    public static void main(String[] args) {
        new Derived();
        new Derived("Hello from Derived");
    }
}
