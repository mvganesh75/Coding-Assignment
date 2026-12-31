import java.util.Arrays;

/**
 * Q6: Function to copy an array to another array.
 */
public class Q6_CopyArray {
    public static int[] copyArray(int[] arr) {
        int[] copy = new int[arr.length];
        for (int i = 0; i < arr.length; i++) {
            copy[i] = arr[i];
        }
        return copy;
    }

    public static void main(String[] args) {
        int[] original = {1, 2, 3, 4, 5};
        int[] copied = copyArray(original);
        System.out.println("Original: " + Arrays.toString(original));
        System.out.println("Copied:   " + Arrays.toString(copied));
    }
}
