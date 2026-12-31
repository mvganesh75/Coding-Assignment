/**
 * Q14: Method to find the second largest number in an array (duplicate question in PDF).
 */
public class Q14_SecondLargest {
    public static int findSecondLargest(int[] arr) {
        if (arr.length < 2) {
            throw new IllegalArgumentException("Array must have at least 2 elements");
        }
        int largest = Integer.MIN_VALUE;
        int secondLargest = Integer.MIN_VALUE;

        for (int num : arr) {
            if (num > largest) {
                secondLargest = largest;
                largest = num;
            } else if (num > secondLargest && num != largest) {
                secondLargest = num;
            }
        }
        if (secondLargest == Integer.MIN_VALUE) {
            throw new IllegalArgumentException("No distinct second largest element found");
        }
        return secondLargest;
    }

    public static void main(String[] args) {
        int[] numbers = {50, 20, 40, 10, 30};
        System.out.println("Second largest: " + findSecondLargest(numbers));
    }
}
