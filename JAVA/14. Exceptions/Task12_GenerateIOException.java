import java.io.BufferedReader;
import java.io.IOException;
import java.io.StringReader;

/**
 * 14. Exceptions - Task 12
 * Write a program to generate IOException.
 */
public class Task12_GenerateIOException {
    public static void main(String[] args) {
        try {
            BufferedReader reader = new BufferedReader(new StringReader("Hello"));
            reader.close();
            // Attempting to read from a closed stream triggers IOException
            reader.readLine();
        } catch (IOException e) {
            System.out.println("Generated IOException: " + e);
        }
    }
}
