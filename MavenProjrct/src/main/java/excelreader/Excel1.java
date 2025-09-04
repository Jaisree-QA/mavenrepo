package excelreader;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class Excel1 {
    static FileInputStream f; // excel file 
    static XSSFWorkbook w;    // workbook
    static XSSFSheet s;       // sheet

    public static String getStringData(int a, int b) throws IOException {
        // Use forward slashes for Mac path
        f = new FileInputStream("/Users/jaia/Desktop/projectRoot/Book1.xlsx");
        w = new XSSFWorkbook(f);
        s = w.getSheet("Sheet1");
        XSSFRow r = s.getRow(a);
        XSSFCell c = r.getCell(b);
        return c.getStringCellValue();
    }

    public static String getIntegerData(int a, int b) throws IOException {
        f = new FileInputStream("/Users/jaia/Desktop/projectRoot/Book1.xlsx");
        w = new XSSFWorkbook(f);
        s = w.getSheet("Sheet1");
        XSSFRow r = s.getRow(a);
        XSSFCell c = r.getCell(b);
        int y = (int) c.getNumericCellValue(); // typecasting double -> int
        return String.valueOf(y);
    }
}