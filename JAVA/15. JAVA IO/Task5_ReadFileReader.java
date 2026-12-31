import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

/**
 * 15. JAVA IO - Task 5
 * Write a program to read text from .txt file using FileReader.
 */
public class Task5_ReadFileReader {
    public static void main(String[] args) {
        File file = new File("sample_filereader.txt");
        try {
            if (!file.exists()) {
                try (FileWriter fw = new FileWriter(file)) {
                    fw.write("Hello from FileReader!");
                }
            }

            try (FileReader fr = new FileReader(file)) {
                int ch;
                System.out.print("Read using FileReader: ");
                while ((ch = fr.read()) != -1) {
                    System.out.print((char) ch);
                }
                System.out.println();
            }
        } catch (IOException e) {
            System.out.println("IO Error: " + e.getMessage());
        }
    }
}
