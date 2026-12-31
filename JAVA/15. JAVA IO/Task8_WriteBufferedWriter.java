import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

/**
 * 15. JAVA IO - Task 8
 * Write text to a .txt file using BufferedWriter.
 */
public class Task8_WriteBufferedWriter {
    public static void main(String[] args) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter("buffered_writer_output.txt"))) {
            bw.write("Line 1: Written using BufferedWriter.");
            bw.newLine();
            bw.write("Line 2: Efficient buffered character output.");
            System.out.println("Successfully wrote to buffered_writer_output.txt using BufferedWriter.");
        } catch (IOException e) {
            System.out.println("IO Error: " + e.getMessage());
        }
    }
}
