package util;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Properties;

import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class Utilities {

	public static String getProperty(String key) {

		File file = new File("src/test/resources/data.properties");

		Properties prop = null;
		try {
			FileInputStream s;
			s = new FileInputStream(file);
			prop = new Properties();
			prop.load(s);

		} catch (IOException e) {

			e.printStackTrace();
		}

		return prop.getProperty(key);

	}

	public static ArrayList<Object> readExcelData(String sheetName)
			throws org.apache.poi.openxml4j.exceptions.InvalidFormatException, IOException {
		File file = new File("src\\test\\resources\\UserData.xlsx");

		ArrayList<Object> userData = new ArrayList<>();
		XSSFWorkbook xssfWorkbook = null;

		try {

			xssfWorkbook = new XSSFWorkbook(file);
			XSSFSheet sheet = xssfWorkbook.getSheet(sheetName);
			int lastRow = sheet.getLastRowNum();

			for (int i = 1; i <= lastRow; i++) {

				XSSFRow row = sheet.getRow(i);
				int lastCellNumber = row.getLastCellNum();
				for (int j = 0; j < lastCellNumber; j++) {

					XSSFCell cell = row.getCell(j);
					if (cell.getCellType() == CellType.NUMERIC) {
						userData.add(cell.getNumericCellValue());
					}
					if (cell.getCellType() == CellType.STRING) {
						userData.add(cell.getStringCellValue());
					}
				}
			}
		} catch (IOException e) {
			e.printStackTrace();
		} finally {
			xssfWorkbook.close();

		}

		return userData;
	}
	public static String[] getRowData( int rowNumber) {

        String[] data = null;
        File fis = new File("src/test/resources/UserData.xlsx");
        XSSFWorkbook wb=null;
        try {
            
             wb = new XSSFWorkbook(fis);
            XSSFSheet sheet = wb.getSheetAt(0);

            XSSFRow row = sheet.getRow(rowNumber);

            int cellCount = row.getLastCellNum();
            data = new String[cellCount];

            for (int i = 0; i < cellCount; i++) {
                data[i] = row.getCell(i).toString();
            }

            wb.close();
            

        } catch (Exception e) {
            e.printStackTrace();
        }

        return data;
    }

}
