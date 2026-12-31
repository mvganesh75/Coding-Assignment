import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;

/**
 * 15. JAVA IO - Task 3
 * Read text from a .txt file using BufferedInputStream.
 */
public class Task3_ReadBufferedInputStream {
    public static void main(String[] args) {
        File file = new File("sample_buffered_input.txt");
        try {
            if (!file.exists()) {
                try (FileOutputStream fos = new FileOutputStream(file)) {
                    fos.write("Hello from BufferedInputStream!".getBytes(StandardCharsets.UTF_8));
                }
            }

            try (BufferedInputStream bis = new BufferedInputStream(new FileInputStream(file))) {
                int data;
                System.out.print("Read using BufferedInputStream: ");
                while ((data = bis.read()) != -1) {
                    System.out.print((char) data);
                }
                System.out.println();
            }
        } catch (IOException e) {
            System.out.println("IO Error: " + e.getMessage());
        }
    }
}
