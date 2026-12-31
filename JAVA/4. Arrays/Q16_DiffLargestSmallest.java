/**
 * Q16: Function to get the difference of largest and smallest value.
 */
public class Q16_DiffLargestSmallest {
    public static int diffMaxMin(int[] arr) {
        if (arr.length == 0) {
            throw new IllegalArgumentException("Array must not be empty");
        }
        int min = arr[0];
        int max = arr[0];
        for (int num : arr) {
            if (num < min) min = num;
            if (num > max) max = num;
        }
        return max - min;
    }

    public static void main(String[] args) {
        int[] numbers = {15, 42, 7, 88, 23};
        System.out.println("Difference (max - min): " + diffMaxMin(numbers));
    }
}
