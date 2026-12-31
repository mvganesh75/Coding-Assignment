/**
 * 10. Interfaces - Task 10
 * Create an interface with private, public and protected fields.
 *
 * Note: In Java, all fields declared in an interface are implicitly
 * `public static final`. Declaring `private` or `protected` fields in an
 * interface causes a compile-time error ("modifier private/protected not allowed here").
 * The invalid declarations are shown in comments below so this file compiles cleanly.
 */
public class Task10_InterfaceFieldModifiers {
    interface FieldDemoInterface {
        public int PUBLIC_VAL = 10; // implicitly public static final

        // Compile-time error: modifier private not allowed here
        // private int PRIVATE_VAL = 20;

        // Compile-time error: modifier protected not allowed here
        // protected int PROTECTED_VAL = 30;
    }

    public static void main(String[] args) {
        System.out.println("Public interface field PUBLIC_VAL = " + FieldDemoInterface.PUBLIC_VAL);
        System.out.println("Note: Interface fields cannot be private or protected in Java; they are always public static final.");
    }
}
