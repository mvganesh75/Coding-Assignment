/**
 * Q4: Print the odd and even numbers from 1 to 20.
 */
public class Q4_OddAndEven {
    public static void main(String[] args) {
        System.out.print("Even numbers: ");
        for (int i = 1; i <= 20; i++) {
            if (i % 2 == 0) {
                System.out.print(i + " ");
            }
        }
        System.out.println();

        System.out.print("Odd numbers: ");
        for (int i = 1; i <= 20; i++) {
            if (i % 2 != 0) {
                System.out.print(i + " ");
            }
        }
        System.out.println();
    }
}
