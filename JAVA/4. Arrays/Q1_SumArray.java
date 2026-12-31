/**
 * Q1: Function to add integer values of an array.
 */
public class Q1_SumArray {
    public static int sumArray(int[] arr) {
        int sum = 0;
        for (int num : arr) {
            sum += num;
        }
        return sum;
    }

    public static void main(String[] args) {
        int[] numbers = {10, 20, 30, 40, 50};
        System.out.println("Sum of array: " + sumArray(numbers));
    }
}
