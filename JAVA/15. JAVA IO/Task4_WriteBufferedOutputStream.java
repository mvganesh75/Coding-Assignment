import java.io.BufferedOutputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;

/**
 * 15. JAVA IO - Task 4
 * Write text to a .txt file using BufferedOutputStream.
 */
public class Task4_WriteBufferedOutputStream {
    public static void main(String[] args) {
        String text = "Hello, this text was written using BufferedOutputStream!";
        try (BufferedOutputStream bos = new BufferedOutputStream(new FileOutputStream("buffered_output.txt"))) {
            bos.write(text.getBytes(StandardCharsets.UTF_8));
            bos.flush();
            System.out.println("Successfully wrote to buffered_output.txt using BufferedOutputStream.");
        } catch (IOException e) {
            System.out.println("IO Error: " + e.getMessage());
        }
    }
}
