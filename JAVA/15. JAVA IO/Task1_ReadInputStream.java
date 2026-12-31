import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;

/**
 * 15. JAVA IO - Task 1
 * Write a program to read text from .txt file using InputStream.
 */
public class Task1_ReadInputStream {
    public static void main(String[] args) {
        File file = new File("sample_inputstream.txt");
        try {
            if (!file.exists()) {
                try (FileOutputStream fos = new FileOutputStream(file)) {
                    fos.write("Hello from InputStream!".getBytes(StandardCharsets.UTF_8));
                }
            }

            try (InputStream is = new FileInputStream(file)) {
                int byteData;
                System.out.print("Read using InputStream: ");
                while ((byteData = is.read()) != -1) {
                    System.out.print((char) byteData);
                }
                System.out.println();
            }
        } catch (IOException e) {
            System.out.println("IO Error: " + e.getMessage());
        }
    }
}
