import java.util.Arrays;

/**
 * Q9: Function to reverse an array of integer values.
 */
public class Q9_ReverseArray {
    public static void reverse(int[] arr) {
        int left = 0, right = arr.length - 1;
        while (left < right) {
            int temp = arr[left];
            arr[left] = arr[right];
            arr[right] = temp;
            left++;
            right--;
        }
    }

    public static void main(String[] args) {
        int[] numbers = {1, 2, 3, 4, 5};
        System.out.println("Original: " + Arrays.toString(numbers));
        reverse(numbers);
        System.out.println("Reversed: " + Arrays.toString(numbers));
    }
}
