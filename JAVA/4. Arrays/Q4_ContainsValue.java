/**
 * Q4: Function to test if array contains a specific value.
 */
public class Q4_ContainsValue {
    public static boolean contains(int[] arr, int target) {
        for (int num : arr) {
            if (num == target) {
                return true;
            }
        }
        return false;
    }

    public static void main(String[] args) {
        int[] numbers = {5, 12, 23, 34, 45};
        System.out.println("Contains 23: " + contains(numbers, 23));
        System.out.println("Contains 99: " + contains(numbers, 99));
    }
}
