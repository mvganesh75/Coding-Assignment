import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.Set;

/**
 * Q12: Method to remove duplicate elements from an array.
 */
public class Q12_RemoveDuplicates {
    public static int[] removeDuplicates(int[] arr) {
        Set<Integer> unique = new LinkedHashSet<>();
        for (int num : arr) {
            unique.add(num);
        }
        int[] result = new int[unique.size()];
        int i = 0;
        for (int num : unique) {
            result[i++] = num;
        }
        return result;
    }

    public static void main(String[] args) {
        int[] numbers = {10, 20, 10, 30, 20, 40};
        System.out.println("Original: " + Arrays.toString(numbers));
        System.out.println("Without duplicates: " + Arrays.toString(removeDuplicates(numbers)));
    }
}
