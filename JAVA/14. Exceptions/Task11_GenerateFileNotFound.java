import java.io.FileInputStream;
import java.io.FileNotFoundException;

/**
 * 14. Exceptions - Task 11
 * Write a program to generate FileNotFoundException.
 */
public class Task11_GenerateFileNotFound {
    public static void main(String[] args) {
        try {
            FileInputStream fis = new FileInputStream("non_existent_file_12345.txt");
            fis.close();
        } catch (FileNotFoundException e) {
            System.out.println("Generated FileNotFoundException: " + e);
        } catch (Exception e) {
            System.out.println("Other exception: " + e);
        }
    }
}
