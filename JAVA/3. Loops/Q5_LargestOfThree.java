/**
 * Q5: Print the largest number among three numbers.
 */
public class Q5_LargestOfThree {
    public static void main(String[] args) {
        int a = 25, b = 42, c = 17;

        int largest;
        if (a >= b && a >= c) {
            largest = a;
        } else if (b >= a && b >= c) {
            largest = b;
        } else {
            largest = c;
        }

        System.out.println("Largest among " + a + ", " + b + ", " + c + " is: " + largest);
    }
}
