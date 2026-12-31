/**
 * Q15: Method to find number of even numbers and odd numbers in an array.
 */
public class Q15_CountEvenOdd {
    public static void countEvenOdd(int[] arr) {
        int evenCount = 0;
        int oddCount = 0;
        for (int num : arr) {
            if (num % 2 == 0) {
                evenCount++;
            } else {
                oddCount++;
            }
        }
        System.out.println("Even count: " + evenCount);
        System.out.println("Odd count:  " + oddCount);
    }

    public static void main(String[] args) {
        int[] numbers = {1, 2, 3, 4, 5, 6, 7, 8, 9};
        countEvenOdd(numbers);
    }
}
