/**
 * 13. Method Overloading - Task 2
 * Write two methods with the same name but different number of parameters
 * of different data type and call the methods from main method.
 */
public class Task2_DiffNumParamsDiffType {
    static void show(int a) {
        System.out.println("1 parameter (int): " + a);
    }

    static void show(String s, double d) {
        System.out.println("2 parameters (String, double): " + s + ", " + d);
    }

    public static void main(String[] args) {
        show(42);
        show("Pi", 3.14);
    }
}
