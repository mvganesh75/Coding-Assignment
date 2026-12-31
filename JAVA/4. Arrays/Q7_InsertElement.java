import java.util.Arrays;

/**
 * Q7: Function to insert an element at a specific position in the array.
 */
public class Q7_InsertElement {
    public static int[] insertAt(int[] arr, int index, int value) {
        if (index < 0 || index > arr.length) {
            throw new IndexOutOfBoundsException("Invalid index: " + index);
        }
        int[] result = new int[arr.length + 1];
        for (int i = 0; i < index; i++) {
            result[i] = arr[i];
        }
        result[index] = value;
        for (int i = index; i < arr.length; i++) {
            result[i + 1] = arr[i];
        }
        return result;
    }

    public static void main(String[] args) {
        int[] numbers = {10, 20, 40, 50};
        System.out.println("Original: " + Arrays.toString(numbers));
        System.out.println("After inserting 30 at index 2: " + Arrays.toString(insertAt(numbers, 2, 30)));
    }
}
