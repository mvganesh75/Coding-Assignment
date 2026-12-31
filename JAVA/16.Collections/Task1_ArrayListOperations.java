import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;

/**
 * 16. Collections - Task 1
 * Create an ArrayList of type String with 10 string elements and perform all required operations.
 */
public class Task1_ArrayListOperations {
    public static void main(String[] args) {
        // 1. Create an ArrayList of type String with 10 string elements
        ArrayList<String> list = new ArrayList<>(Arrays.asList(
            "Apple", "Banana", "Cherry", "Date", "Elderberry",
            "Fig", "Grape", "Honeydew", "Kiwi", "Lemon"
        ));
        System.out.println("Initial ArrayList (10 elements): " + list);

        // 2. Add an element to the ArrayList
        list.add("Mango");
        System.out.println("After adding 'Mango': " + list);

        // 3. Iterate through the ArrayList by using Iterator object
        System.out.print("Iterating using Iterator: ");
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            System.out.print(it.next() + (it.hasNext() ? ", " : ""));
        }
        System.out.println();

        // 4. Add an element at a specific index
        list.add(2, "Blueberry");
        System.out.println("After adding 'Blueberry' at index 2: " + list);

        // 5. Remove an element from the ArrayList, Remove at an index
        list.remove("Date");
        System.out.println("After removing 'Date': " + list);
        String removedAtIndex = list.remove(4);
        System.out.println("After removing element at index 4 ('" + removedAtIndex + "'): " + list);

        // 6. Update the element at a specific index
        list.set(1, "Blackberry");
        System.out.println("After updating index 1 to 'Blackberry': " + list);

        // 7. Check the element is present at a particular index
        int checkIndex = 3;
        boolean indexValid = checkIndex >= 0 && checkIndex < list.size() && list.get(checkIndex) != null;
        System.out.println("Is an element present at index " + checkIndex + "? " + indexValid +
                           (indexValid ? " (Value: " + list.get(checkIndex) + ")" : ""));

        // 8. Get an element at a particular index
        System.out.println("Element at index 0: " + list.get(0));

        // 9. Find out the size of the ArrayList
        System.out.println("Size of ArrayList: " + list.size());

        // 10. Check the given element is present in the ArrayList
        System.out.println("Contains 'Mango'? " + list.contains("Mango"));
        System.out.println("Contains 'Date'? " + list.contains("Date"));

        // 11. Remove all elements of the ArrayList
        list.clear();
        System.out.println("After clear(), list: " + list + ", isEmpty: " + list.isEmpty());
    }
}
