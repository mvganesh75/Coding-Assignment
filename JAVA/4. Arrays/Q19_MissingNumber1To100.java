/**
 * Q19: Function to find the missing number of a sorted array of 1 to 100.
 */
public class Q19_MissingNumber1To100 {
    public static int findMissingNumber(int[] arr, int n) {
        int expectedSum = n * (n + 1) / 2;
        int actualSum = 0;
        for (int num : arr) {
            actualSum += num;
        }
        return expectedSum - actualSum;
    }

    public static void main(String[] args) {
        // Build sorted array of 1..100 missing 57
        int[] arr = new int[99];
        int idx = 0;
        for (int i = 1; i <= 100; i++) {
            if (i != 57) {
                arr[idx++] = i;
            }
        }
        System.out.println("Missing number: " + findMissingNumber(arr, 100));
    }
}
