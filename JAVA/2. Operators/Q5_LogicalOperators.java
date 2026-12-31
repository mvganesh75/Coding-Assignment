/**
 * Q5: Programs on Logical AND (&&), Logical OR (||), and Logical NOT (!) operators.
 */
public class Q5_LogicalOperators {
    public static void main(String[] args) {
        boolean cond1 = true;
        boolean cond2 = false;

        System.out.println("cond1 && cond2: " + (cond1 && cond2));
        System.out.println("cond1 || cond2: " + (cond1 || cond2));
        System.out.println("!cond1: " + (!cond1));
        System.out.println("!cond2: " + (!cond2));

        int a = 10, b = 20, c = 30;
        System.out.println("(a < b && b < c): " + (a < b && b < c));
        System.out.println("(a > b || b < c): " + (a > b || b < c));
        System.out.println("!(a == b): " + (!(a == b)));
    }
}
