/**
 * 13. Method Overloading - Task 5
 * Write two methods with the same name, number of parameters and data type
 * but different return type.
 *
 * Note: In Java, method overloading is resolved ONLY by method name and
 * parameter list (number, types, and order of parameters). Return type is NOT
 * part of the method signature for overloading. Defining two methods with the
 * same name and parameter types but different return types causes a compile-time error.
 * The conflicting method is commented out below so this file compiles cleanly.
 */
public class Task5_DifferentReturnType {
    static int calculate(int a, int b) {
        return a + b;
    }

    /*
     * Compile-time error: method calculate(int,int) is already defined in class Task5_DifferentReturnType
     *
     * static double calculate(int a, int b) {
     *     return (double) (a + b);
     * }
     */

    public static void main(String[] args) {
        System.out.println("calculate(5, 10) = " + calculate(5, 10));
        System.out.println("Note: Changing only the return type does NOT overload a method in Java.");
    }
}
