import java.io.FileWriter;
import java.io.IOException;

/**
 * 15. JAVA IO - Task 6
 * Write a program to write text to .txt file using FileWriter.
 */
public class Task6_WriteFileWriter {
    public static void main(String[] args) {
        try (FileWriter fw = new FileWriter("file_writer_output.txt")) {
            fw.write("Hello, this text was written using FileWriter!");
            System.out.println("Successfully wrote to file_writer_output.txt using FileWriter.");
        } catch (IOException e) {
            System.out.println("IO Error: " + e.getMessage());
        }
    }
}
