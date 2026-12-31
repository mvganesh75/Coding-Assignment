/**
 * 13. Method Overloading - Task 1
 * Write two methods with the same name but different number of parameters
 * of same type and call the methods from main method.
 */
public class Task1_DiffNumParamsSameType {
    static void add(int a, int b) {
        System.out.println("Sum of 2 ints: " + (a + b));
    }

    static void add(int a, int b, int c) {
        System.out.println("Sum of 3 ints: " + (a + b + c));
    }

    public static void main(String[] args) {
        add(10, 20);
        add(10, 20, 30);
    }
}
