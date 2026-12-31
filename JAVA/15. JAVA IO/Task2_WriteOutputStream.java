import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.charset.StandardCharsets;

/**
 * 15. JAVA IO - Task 2
 * Write a program to write text to .txt file using OutputStream.
 */
public class Task2_WriteOutputStream {
    public static void main(String[] args) {
        String text = "Hello, this text was written using OutputStream!";
        try (OutputStream os = new FileOutputStream("output_stream.txt")) {
            os.write(text.getBytes(StandardCharsets.UTF_8));
            System.out.println("Successfully wrote to output_stream.txt using OutputStream.");
        } catch (IOException e) {
            System.out.println("IO Error: " + e.getMessage());
        }
    }
}
