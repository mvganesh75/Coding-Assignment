/**
 * Q6: Print even numbers between 10 and 100 using while loop.
 */
public class Q6_Even10To100While {
    public static void main(String[] args) {
        int i = 10;
        while (i <= 100) {
            if (i % 2 == 0) {
                System.out.print(i + " ");
            }
            i++;
        }
        System.out.println();
    }
}
