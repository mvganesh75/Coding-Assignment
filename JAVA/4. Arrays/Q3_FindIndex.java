/**
 * Q3: Program to find the index of an array element.
 */
public class Q3_FindIndex {
    public static int findIndex(int[] arr, int target) {
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == target) {
                return i;
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        int[] numbers = {10, 25, 30, 45, 50};
        int target = 30;
        int index = findIndex(numbers, target);
        System.out.println("Index of " + target + ": " + index);
    }
}
