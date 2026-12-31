import java.util.HashSet;
import java.util.Set;

/**
 * Q10: Function to find the duplicate values of an array.
 */
public class Q10_FindDuplicates {
    public static Set<Integer> findDuplicates(int[] arr) {
        Set<Integer> seen = new HashSet<>();
        Set<Integer> duplicates = new HashSet<>();
        for (int num : arr) {
            if (!seen.add(num)) {
                duplicates.add(num);
            }
        }
        return duplicates;
    }

    public static void main(String[] args) {
        int[] numbers = {1, 2, 3, 2, 4, 5, 1, 6};
        System.out.println("Duplicates: " + findDuplicates(numbers));
    }
}
