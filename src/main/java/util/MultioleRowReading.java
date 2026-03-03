package util;

import java.io.File;
import java.io.IOException;

import org.apache.poi.openxml4j.exceptions.InvalidFormatException;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class MultioleRowReading {

	public static void main(String[] args) throws InvalidFormatException, IOException {
		
		File file = new File("src\\test\\resources\\UserData.xlsx");

	    XSSFWorkbook book = new XSSFWorkbook(file);
	    XSSFSheet sheet = book.getSheet("Sheet1");
	    
	    int row =  sheet.getLastRowNum();
	    int cells = sheet.getRow(1).getLastCellNum();
	    
	    System.out.println("Total Rows :" +row);
	    System.out.println("Total Cells :" +cells);
	    
	    for(int i=0;i<=row;i++) {
	    	
	    	XSSFRow currontRow = sheet.getRow(i);
	    	
	    	for(int j=0;j<cells;j++)
	    	{
	    		XSSFCell cell = currontRow.getCell(j);
	    		System.out.print(cell.toString()+"\t");
	    	}
	    	
	    	System.out.println("");
	    }
	    book.close();
	    
	    
	}

}
