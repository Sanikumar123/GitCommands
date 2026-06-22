package utils;

import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.HashMap;

public class ExcelUtils {
    static FileInputStream fin;
    static XSSFWorkbook wb = null;
    public static Object[][] getTestData(String filePath, String sheetName)
    {
        try {
            fin  = new FileInputStream(filePath);
        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        }

        try {
            wb = new XSSFWorkbook(fin);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        XSSFSheet sheet= wb.getSheet(sheetName);
        int rowNum =  sheet.getLastRowNum();
        XSSFRow row = sheet.getRow(0);
        int colNum = row.getLastCellNum();

        Object[][] data = new Object[rowNum][1];

        for(int i =1;i<=rowNum;i++)
        {
            HashMap<String, String> map = new HashMap<String, String>();
            for(int j=0;j<colNum;j++)
            {
                String key = sheet.getRow(0).getCell(j).getStringCellValue();
                String value = sheet.getRow(i).getCell(j).getStringCellValue();
                map.put(key,value);
            }
            data[i-1][0]=map;


        }
        return data;



    }
}
