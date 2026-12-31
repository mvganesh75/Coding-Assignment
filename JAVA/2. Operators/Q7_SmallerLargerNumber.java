/**
 * Q7: Print the smaller and larger number.
 */
public class Q7_SmallerLargerNumber {
    public static void main(String[] args) {
        int a = 45;
        int b = 18;

        int smaller = (a < b) ? a : b;
        int larger = (a > b) ? a : b;

        System.out.println("Numbers: " + a + " and " + b);
        System.out.println("Smaller number: " + smaller);
        System.out.println("Larger number: " + larger);
    }
}
