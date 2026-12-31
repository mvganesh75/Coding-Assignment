/**
 * 12. Constructors - Task 3
 * Apply private, public, protected and default access modifiers to the constructor.
 */
public class Task3_ConstructorAccessModifiers {
    // Public constructor
    public Task3_ConstructorAccessModifiers() {
        System.out.println("Public constructor called.");
    }

    // Protected constructor
    protected Task3_ConstructorAccessModifiers(int a) {
        System.out.println("Protected constructor called with int: " + a);
    }

    // Default (package-private) constructor
    Task3_ConstructorAccessModifiers(String s) {
        System.out.println("Default (package-private) constructor called with String: " + s);
    }

    // Private constructor (accessible only within this class)
    private Task3_ConstructorAccessModifiers(int a, String s) {
        System.out.println("Private constructor called with int: " + a + ", String: " + s);
    }

    public static void main(String[] args) {
        new Task3_ConstructorAccessModifiers();
        new Task3_ConstructorAccessModifiers(10);
        new Task3_ConstructorAccessModifiers("Java");
        new Task3_ConstructorAccessModifiers(20, "Private");
    }
}
