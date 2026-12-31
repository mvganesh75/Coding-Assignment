import java.util.Arrays;

/**
 * Q11: Splitting strings with split().
 */
public class Q11_SplitString {
    public static void main(String[] args) {
        String csv = "Java,Python,C++,JavaScript";
        String[] languages = csv.split(",");
        System.out.println("Split result: " + Arrays.toString(languages));
    }
}
