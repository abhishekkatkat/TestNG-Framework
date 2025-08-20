package TestCases;

import java.io.FileInputStream;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.xssf.usermodel.*;
import org.testng.annotations.DataProvider;

public class DDTApachePOITestCase {

    @DataProvider(name = "Exceldata")
    public Object[][] exceldataprovide() {
        return getExcelData("C:\\Users\\AK\\eclipse-workspace\\TestNG\\src\\test\\resources\\TestExcel.xlsx", "sheet1");
    }

    public String[][] getExcelData(String filename, String sheetname) {
        String[][] data = null;
        try {
            FileInputStream fs = new FileInputStream(filename);
            XSSFWorkbook wb = new XSSFWorkbook(fs);
            XSSFSheet sheet = wb.getSheet(sheetname);
            int noOfrows = sheet.getPhysicalNumberOfRows();
            int noOfcolumns = sheet.getRow(0).getLastCellNum();

            data = new String[noOfrows-1][noOfcolumns];

            for (int i = 1; i < noOfrows; i++) {
                XSSFRow row = sheet.getRow(i);
                for (int j = 0; j < noOfcolumns; j++) {
                    Cell cell = row.getCell(j);
                    data[i-1][j] = cell.getStringCellValue();
                }
            }
            wb.close();
        } catch (Exception e) {
            System.out.println("Exception is " + e.getMessage());
        }
        return data;
    }
}
