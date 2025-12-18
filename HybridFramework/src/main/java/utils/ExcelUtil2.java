package utils;

import org.apache.poi.ss.usermodel.*;
import java.io.FileInputStream;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelUtil2 {
	 static Workbook workbook ;
	 static Sheet sheet;

    public  ExcelUtil2(String sheetName ) {
    	try {
    		String excel_path = System.getProperty("user.dir") + "/src/main/resources/POM_Form_TestData.xlsx";

    		FileInputStream fis = new FileInputStream(excel_path);
            
            workbook = WorkbookFactory.create(fis);
            
            sheet = workbook.getSheet(sheetName);
            
        } catch (Exception e) { //file is missing
            e.printStackTrace();
        }
    }
    	
    	public int getRowCount() {
            return sheet.getPhysicalNumberOfRows();
        }

        public String getCellData(int row, int col) {
            return sheet.getRow(row).getCell(col).toString();
        }
    	
        
    	
    	
    	
    	
    	
    	
    	
    	/* try {
            // Load/open the file, allows java to read
            FileInputStream fis = new FileInputStream("src/main/resources/TestData.xlsx");
            //contains entire Excel file,contains all sheets inside it
            Workbook workbook = WorkbookFactory.create(fis);
            //this will go to the sheet inside excel
            Sheet sheet = workbook.getSheet(sheetName);
            // Read values from the row and columns inside excel
            Row row = sheet.getRow(rowNumber);
            Cell cell = row.getCell(columnNumber);
            // Return data as String, so we can use it in our test
            return cell.getStringCellValue();
        }
        catch (Exception e) { //file is missing,sheet/row/column name is wrong
            e.printStackTrace();
            return null;
        }*/
    }

	

