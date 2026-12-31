/**
 * Q13: Multiple if-else statement (Largest number in 10, 20, and 30).
 */
public class Q13_LargestIfElse {
    public static void main(String[] args) {
        int a = 10, b = 20, c = 30;

        if (a > b && a > c) {
            System.out.println("Largest is: " + a);
        } else if (b > a && b > c) {
            System.out.println("Largest is: " + b);
        } else {
            System.out.println("Largest is: " + c);
        }
    }
}
