/**
 * 12. Constructors - Task 4
 * Write constructors with return type int and String.
 *
 * Note: In Java, constructors CANNOT have a return type (not even void).
 * If you specify a return type like `int` or `String` before a method with the
 * same name as the class, Java treats it as a REGULAR METHOD, NOT a constructor.
 */
public class Task4_ConstructorReturnType {
    // Actual constructor (no return type)
    Task4_ConstructorReturnType() {
        System.out.println("Actual constructor called (no return type).");
    }

    // Treated as a regular method returning int, NOT a constructor
    int Task4_ConstructorReturnType(int x) {
        System.out.println("Method named Task4_ConstructorReturnType returning int.");
        return x * 2;
    }

    // Treated as a regular method returning String, NOT a constructor
    String Task4_ConstructorReturnType(String s) {
        System.out.println("Method named Task4_ConstructorReturnType returning String.");
        return "Hello, " + s;
    }

    public static void main(String[] args) {
        Task4_ConstructorReturnType obj = new Task4_ConstructorReturnType();
        System.out.println("Returned int: " + obj.Task4_ConstructorReturnType(5));
        System.out.println("Returned String: " + obj.Task4_ConstructorReturnType("World"));
    }
}
