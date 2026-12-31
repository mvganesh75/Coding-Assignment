import java.util.HashMap;
import java.util.Map;

/**
 * 16. Collections - Task 2
 * Create a HashMap with at least 10 key-value pairs of Student ID and Name
 * and perform all required operations.
 */
public class Task2_HashMapOperations {
    @SuppressWarnings("unchecked")
    public static void main(String[] args) {
        // 1. Create a HashMap with at least 10 key-value pairs (Student ID -> Name)
        HashMap<Integer, String> studentMap = new HashMap<>();
        studentMap.put(101, "Aarav");
        studentMap.put(102, "Bhavna");
        studentMap.put(103, "Chirag");
        studentMap.put(104, "Divya");
        studentMap.put(105, "Eshan");
        studentMap.put(106, "Farah");
        studentMap.put(107, "Gaurav");
        studentMap.put(108, "Hema");
        studentMap.put(109, "Ishaan");
        studentMap.put(110, "Jaya");
        System.out.println("Initial HashMap (10 entries): " + studentMap);

        // 2. Insert a Key-value mapping into the map
        studentMap.put(111, "Karan");
        System.out.println("After inserting (111, Karan): " + studentMap);

        // 3. Fetch the value of a Key
        System.out.println("Value for key 104: " + studentMap.get(104));

        // 4. Create a clone/copy of HashMap
        HashMap<Integer, String> clonedMap = (HashMap<Integer, String>) studentMap.clone();
        System.out.println("Cloned HashMap: " + clonedMap);

        // 5. Check if the given Key is in the Map
        System.out.println("Contains key 105? " + studentMap.containsKey(105));

        // 6. Check if the value is in the Map
        System.out.println("Contains value 'Divya'? " + studentMap.containsValue("Divya"));

        // 7. Check if the map is empty
        System.out.println("Is studentMap empty? " + studentMap.isEmpty());

        // 8. Print the size of the Map to the console
        System.out.println("Size of studentMap: " + studentMap.size());

        // 9. Print all the Keys of the map to the console
        System.out.println("All Keys: " + studentMap.keySet());

        // (Also printing all Values for completeness)
        System.out.println("All Values: " + studentMap.values());

        // 10. Remove a specific Key-value pair
        studentMap.remove(103);
        System.out.println("After removing key 103: " + studentMap);

        // 11. Copy all the elements of the Map to another Map
        Map<Integer, String> anotherMap = new HashMap<>();
        anotherMap.putAll(studentMap);
        System.out.println("Copied to anotherMap: " + anotherMap);
    }
}
