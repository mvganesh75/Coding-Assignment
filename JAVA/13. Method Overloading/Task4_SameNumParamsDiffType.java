/**
 * 13. Method Overloading - Task 4
 * Write two methods with the same name and same number of parameters
 * of different type and call from main method.
 */
public class Task4_SameNumParamsDiffType {
    static void printValue(int a) {
        System.out.println("printValue(int): " + a);
    }

    static void printValue(String s) {
        System.out.println("printValue(String): " + s);
    }

    public static void main(String[] args) {
        printValue(25);
        printValue("Overloading");
    }
}
