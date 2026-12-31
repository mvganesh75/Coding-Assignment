/**
 * Q2: Function to calculate the average value of an array of integers.
 */
public class Q2_AverageArray {
    public static double averageArray(int[] arr) {
        if (arr.length == 0) {
            return 0.0;
        }
        int sum = 0;
        for (int num : arr) {
            sum += num;
        }
        return (double) sum / arr.length;
    }

    public static void main(String[] args) {
        int[] numbers = {10, 20, 30, 40, 50};
        System.out.println("Average of array: " + averageArray(numbers));
    }
}
