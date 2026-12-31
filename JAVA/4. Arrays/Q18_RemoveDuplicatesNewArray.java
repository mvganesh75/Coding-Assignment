import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.Set;

/**
 * Q18: Program to remove the duplicate elements and return the new array.
 */
public class Q18_RemoveDuplicatesNewArray {
    public static int[] removeDuplicatesAndReturn(int[] arr) {
        Set<Integer> set = new LinkedHashSet<>();
        for (int num : arr) {
            set.add(num);
        }
        int[] result = new int[set.size()];
        int idx = 0;
        for (int num : set) {
            result[idx++] = num;
        }
        return result;
    }

    public static void main(String[] args) {
        int[] input = {1, 2, 2, 3, 4, 4, 5};
        int[] unique = removeDuplicatesAndReturn(input);
        System.out.println("New array without duplicates: " + Arrays.toString(unique));
    }
}
