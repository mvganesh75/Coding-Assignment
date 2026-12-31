/**
 * 12. Constructors - Task 2
 * Call the constructors (both default and argument constructors) of super class from a child class.
 */
public class Task2_SuperClassConstructors {
    static class Parent {
        Parent() {
            System.out.println("Parent default constructor called.");
        }

        Parent(String message) {
            System.out.println("Parent argument constructor called: " + message);
        }
    }

    static class Child extends Parent {
        Child() {
            super();
            System.out.println("Child default constructor called.");
        }

        Child(String message) {
            super(message);
            System.out.println("Child argument constructor called.");
        }
    }

    public static void main(String[] args) {
        new Child();
        new Child("Passed to superclass");
    }
}
