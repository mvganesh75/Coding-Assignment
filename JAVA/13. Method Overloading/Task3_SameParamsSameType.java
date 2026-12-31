/**
 * 13. Method Overloading - Task 3
 * Write two methods with the same name and same number of parameters
 * of same type and call from main method.
 *
 * Note: In Java, two methods in the same class with the exact same name,
 * same number of parameters, and same parameter types have the SAME signature
 * and cause a compile-time error: "method display(int) is already defined".
 * The duplicate method is commented out below so this file compiles cleanly.
 */
public class Task3_SameParamsSameType {
    static void display(int a) {
        System.out.println("display(int): " + a);
    }

    /*
     * Compile-time error: method display(int) is already defined in class Task3_SameParamsSameType
     *
     * static void display(int b) {
     *     System.out.println("Duplicate display(int): " + b);
     * }
     */

    public static void main(String[] args) {
        display(100);
        System.out.println("Note: Two methods with the same name, count, and parameter types cannot coexist in the same class.");
    }
}
