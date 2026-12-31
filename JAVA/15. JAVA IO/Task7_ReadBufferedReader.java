import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

/**
 * 15. JAVA IO - Task 7
 * Read text from a .txt file using BufferedReader.
 */
public class Task7_ReadBufferedReader {
    public static void main(String[] args) {
        File file = new File("sample_buffered_reader.txt");
        try {
            if (!file.exists()) {
                try (FileWriter fw = new FileWriter(file)) {
                    fw.write("Line 1: Hello from BufferedReader!\nLine 2: Reading line by line.");
                }
            }

            try (BufferedReader br = new BufferedReader(new FileReader(file))) {
                String line;
                System.out.println("Read using BufferedReader:");
                while ((line = br.readLine()) != null) {
                    System.out.println(line);
                }
            }
        } catch (IOException e) {
            System.out.println("IO Error: " + e.getMessage());
        }
    }
}
