import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

/**
 * 15. JAVA IO - Task 10
 * Write a program to read data from excel.
 *
 * Note: Standard JDK does not include Apache POI for binary .xlsx/.xls files.
 * Below is a compilable, runnable standard-JDK implementation using Excel-compatible
 * CSV format, followed by the Apache POI (XSSFWorkbook) reference code in comments
 * for projects that include `poi-ooxml` on the classpath.
 */
public class Task10_ReadExcel {
    public static void main(String[] args) {
        File csvFile = new File("students_excel.csv");
        try {
            if (!csvFile.exists()) {
                try (FileWriter fw = new FileWriter(csvFile)) {
                    fw.write("ID,Name,Course\n");
                    fw.write("101,Alice,Java\n");
                    fw.write("102,Bob,Python\n");
                }
            }

            System.out.println("Reading Excel-compatible CSV data:");
            try (BufferedReader br = new BufferedReader(new FileReader(csvFile))) {
                String line;
                while ((line = br.readLine()) != null) {
                    String[] cells = line.split(",");
                    System.out.println(String.join(" | ", cells));
                }
            }
        } catch (IOException e) {
            System.out.println("IO Error: " + e.getMessage());
        }

        /*
         * --- Apache POI (.xlsx) Reference Implementation (requires poi-ooxml JAR) ---
         *
         * import org.apache.poi.ss.usermodel.*;
         * import org.apache.poi.xssf.usermodel.XSSFWorkbook;
         *
         * try (FileInputStream fis = new FileInputStream("students.xlsx");
         *      Workbook workbook = new XSSFWorkbook(fis)) {
         *     Sheet sheet = workbook.getSheetAt(0);
         *     for (Row row : sheet) {
         *         for (Cell cell : row) {
         *             System.out.print(cell.toString() + "\t");
         *         }
         *         System.out.println();
         *     }
         * }
         */
    }
}
