import java.util.Arrays;

/**
 * Q5: Function to remove a specific element from an array.
 */
public class Q5_RemoveElement {
    public static int[] removeElement(int[] arr, int target) {
        int count = 0;
        for (int num : arr) {
            if (num == target) {
                count++;
            }
        }
        if (count == 0) {
            return Arrays.copyOf(arr, arr.length);
        }
        int[] result = new int[arr.length - count];
        int idx = 0;
        for (int num : arr) {
            if (num != target) {
                result[idx++] = num;
            }
        }
        return result;
    }

    public static void main(String[] args) {
        int[] numbers = {10, 20, 30, 40, 30, 50};
        System.out.println("Original: " + Arrays.toString(numbers));
        System.out.println("After removing 30: " + Arrays.toString(removeElement(numbers, 30)));
    }
}
