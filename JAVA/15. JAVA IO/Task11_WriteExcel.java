import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

/**
 * 15. JAVA IO - Task 11
 * Write a program to write data to excel.
 *
 * Note: Standard JDK does not include Apache POI for binary .xlsx/.xls files.
 * Below is a compilable, runnable standard-JDK implementation writing Excel-compatible
 * CSV data, followed by the Apache POI (XSSFWorkbook) reference code in comments
 * for projects that include `poi-ooxml` on the classpath.
 */
public class Task11_WriteExcel {
    public static void main(String[] args) {
        String[][] rows = {
            {"ID", "Name", "Score"},
            {"1", "Ananya", "95"},
            {"2", "Karthik", "90"},
            {"3", "Meera", "98"}
        };

        try (BufferedWriter bw = new BufferedWriter(new FileWriter("output_excel.csv"))) {
            for (String[] row : rows) {
                bw.write(String.join(",", row));
                bw.newLine();
            }
            System.out.println("Successfully wrote Excel-compatible data to output_excel.csv");
        } catch (IOException e) {
            System.out.println("IO Error: " + e.getMessage());
        }

        /*
         * --- Apache POI (.xlsx) Reference Implementation (requires poi-ooxml JAR) ---
         *
         * import org.apache.poi.ss.usermodel.*;
         * import org.apache.poi.xssf.usermodel.XSSFWorkbook;
         *
         * try (Workbook workbook = new XSSFWorkbook();
         *      FileOutputStream fos = new FileOutputStream("output.xlsx")) {
         *     Sheet sheet = workbook.createSheet("Students");
         *     Row header = sheet.createRow(0);
         *     header.createCell(0).setCellValue("ID");
         *     header.createCell(1).setCellValue("Name");
         *     header.createCell(2).setCellValue("Score");
         *     workbook.write(fos);
         * }
         */
    }
}
