package Utilities;

import java.io.FileInputStream;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelUtils {

    private static final String FILE_PATH =
            System.getProperty("user.dir")
            + "/src/main/resources/TestData/LoginData.xlsx";

    public static String getTestData(String testCaseName,
                                     String columnName) {

        try (FileInputStream fis = new FileInputStream(FILE_PATH);
             XSSFWorkbook workbook = new XSSFWorkbook(fis)) {

            XSSFSheet sheet = workbook.getSheet("LoginData");

            if (sheet == null) {
                throw new RuntimeException(
                        "Sheet 'LoginData' not found.");
            }

            // Header row is Row 2 (3rd row in Excel)
            Row headerRow = sheet.getRow(2);

            if (headerRow == null) {
                throw new RuntimeException(
                        "Header row not found.");
            }

            // Find the requested column
            int columnIndex = -1;

            for (int i = 0; i < headerRow.getLastCellNum(); i++) {

                Cell cell = headerRow.getCell(i);

                if (cell == null) {
                    continue;
                }

                String header = cell.toString().trim();

                if (header.equalsIgnoreCase(columnName)) {
                    columnIndex = i;
                    break;
                }
            }

            if (columnIndex == -1) {
                throw new RuntimeException(
                        "Column not found: " + columnName);
            }

            // Data starts from Row 3
            for (int i = 3; i <= sheet.getLastRowNum(); i++) {

                Row row = sheet.getRow(i);

                if (row == null) {
                    continue;
                }

                // TestCase is in Column 1
                Cell testCaseCell = row.getCell(1);

                if (testCaseCell == null) {
                    continue;
                }

                String currentTestCase =
                        testCaseCell.toString().trim();

                if (currentTestCase.equalsIgnoreCase(testCaseName)) {

                    Cell cell = row.getCell(columnIndex);

                    if (cell == null) {
                        return "";
                    }

                    return cell.toString().trim();
                }
            }

            throw new RuntimeException(
                    "Test case not found: " + testCaseName);

        } catch (Exception e) {

            throw new RuntimeException(
                    "Failed to read Excel data: "
                    + e.getMessage(), e);
        }
    }
}