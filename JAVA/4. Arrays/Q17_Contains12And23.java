/**
 * Q17: Method to verify if the array contains two specified elements (12, 23).
 */
public class Q17_Contains12And23 {
    public static boolean containsBoth(int[] arr, int val1, int val2) {
        boolean found1 = false;
        boolean found2 = false;
        for (int num : arr) {
            if (num == val1) found1 = true;
            if (num == val2) found2 = true;
        }
        return found1 && found2;
    }

    public static void main(String[] args) {
        int[] numbers = {5, 12, 18, 23, 30};
        System.out.println("Contains 12 and 23: " + containsBoth(numbers, 12, 23));
    }
}
