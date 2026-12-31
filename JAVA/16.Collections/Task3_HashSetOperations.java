import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;

/**
 * 16. Collections - Task 3
 * Create a HashSet with at least 10 elements of type String
 * and write a program covering all the operations of HashSet.
 */
public class Task3_HashSetOperations {
    public static void main(String[] args) {
        // 1. Create a HashSet with 10 String elements
        HashSet<String> set = new HashSet<>(Arrays.asList(
            "Java", "Python", "C++", "JavaScript", "TypeScript",
            "Go", "Rust", "Kotlin", "Swift", "Ruby"
        ));
        System.out.println("Initial HashSet (10 elements): " + set);

        // 2. Add element (and test duplicate rejection)
        set.add("Scala");
        boolean addedDuplicate = set.add("Java");
        System.out.println("Added 'Scala', duplicate 'Java' added? " + addedDuplicate);
        System.out.println("HashSet now: " + set);

        // 3. Size & isEmpty
        System.out.println("Size: " + set.size() + ", isEmpty: " + set.isEmpty());

        // 4. Contains check
        System.out.println("Contains 'Python'? " + set.contains("Python"));

        // 5. Iterate using Iterator
        System.out.print("Iterating via Iterator: ");
        Iterator<String> it = set.iterator();
        while (it.hasNext()) {
            System.out.print(it.next() + (it.hasNext() ? ", " : ""));
        }
        System.out.println();

        // 6. Remove an element
        set.remove("Ruby");
        System.out.println("After removing 'Ruby': " + set);

        // 7. addAll (Union), retainAll (Intersection), removeAll (Difference)
        HashSet<String> otherSet = new HashSet<>(Arrays.asList("Java", "Go", "Dart", "Elixir"));
        HashSet<String> unionSet = new HashSet<>(set);
        unionSet.addAll(otherSet);
        System.out.println("Union (addAll): " + unionSet);

        HashSet<String> intersectionSet = new HashSet<>(set);
        intersectionSet.retainAll(otherSet);
        System.out.println("Intersection (retainAll): " + intersectionSet);

        HashSet<String> diffSet = new HashSet<>(set);
        diffSet.removeAll(otherSet);
        System.out.println("Difference (removeAll): " + diffSet);

        // 8. Convert to array
        String[] arr = set.toArray(new String[0]);
        System.out.println("Converted to array length: " + arr.length);

        // 9. Clone and clear
        @SuppressWarnings("unchecked")
        HashSet<String> cloned = (HashSet<String>) set.clone();
        System.out.println("Cloned HashSet size: " + cloned.size());

        set.clear();
        System.out.println("After clear(), isEmpty: " + set.isEmpty());
    }
}
