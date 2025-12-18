package utils;

import org.apache.poi.ss.usermodel.*;
import java.io.FileInputStream;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelUtil3 {
	
	 private static Workbook workbook;
	 
	    static {
	        try {
	            FileInputStream fis = new FileInputStream("src/main/resources/SampleTestData.xlsx");
	            workbook = WorkbookFactory.create(fis);
	            fis.close();
	        } catch (Exception e) {
	            e.printStackTrace();
	        }
	    }

	    public static String getCellData(String sheetName, int rowNumber, int columnNumber) {

	        Sheet sheet = workbook.getSheet(sheetName);
	        Row row = sheet.getRow(rowNumber);
	        Cell cell = row.getCell(columnNumber);

	        DataFormatter formatter = new DataFormatter();
	        return formatter.formatCellValue(cell); 
	    }
	}
	
	





	
	/* static Workbook workbook ;
	 static Sheet sheet;

    public  static String getCellData(String sheetName,int rowNumber, int columnNumber ) {
    	try {
            
    		
            FileInputStream fis = new FileInputStream("src/main/resources/SampleTestData.xlsx");
            
            Workbook workbook = WorkbookFactory.create(fis);
            
            Sheet sheet = workbook.getSheet(sheetName);
            
            Row row = sheet.getRow(rowNumber);
            Cell cell = row.getCell(columnNumber);
            DataFormatter formatter = new DataFormatter();
            return formatter.formatCellValue(cell);
        }
        catch (Exception e) { //file is missing,sheet/row/column name is wrong
            e.printStackTrace();
        }
    }*/

        
    	
    	
    	
    	
    	
    	
    	
    	

	

