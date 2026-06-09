package utility;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import baseClass.library;


public class excelUtility extends library{

	public String excelread(String sheet, int rownum, int cellnum) throws FileNotFoundException, IOException {
		File path = new File("src/test/resources/TestData/flipkartTestData.xlsx");
		FileInputStream read = new FileInputStream(path);
		@SuppressWarnings("resource")
		Workbook book = new XSSFWorkbook(read);

		Sheet sh = book.getSheet(sheet);
		Row row = sh.getRow(rownum);
		Cell cell = row.getCell(cellnum);
		return cell.getStringCellValue();
	}

	/**
	 * Returns all non-empty string values from a given column in a sheet.
	 * Example: getColumnValues("Testdata", 0) reads column 0 (first column).
	 */
	public String[] getColumnValues(String sheet, int columnIndex) throws FileNotFoundException, IOException {
		File path = new File("src/test/resources/TestData/flipkartTestData.xlsx");
		FileInputStream read = new FileInputStream(path);
		@SuppressWarnings("resource")
		Workbook book = new XSSFWorkbook(read);

		Sheet sh = book.getSheet(sheet);
		int lastRow = sh.getLastRowNum();
		logger.info("**************************read data from excel sheet");
		java.util.List<String> values = new java.util.ArrayList<>();
		for (int r = 1; r <= lastRow; r++) {
			Row row = sh.getRow(r);
			if (row == null) continue;
			Cell cell = row.getCell(columnIndex);
			if (cell == null) continue;
			cell.toString();
			String v = cell.getStringCellValue();
			
			if (v != null) {
				v = v.trim();
				if (!v.isEmpty()) {
					values.add(v);
				}
			}
		}
		book.close();

		return values.toArray(new String[0]);
	}
	
	public void writeValuestoExistingExcel(String sheet,int rownum, int cellnum, String Text) throws FileNotFoundException, IOException  {
		File path = new File("src/test/resources/TestData/flipkartTestData.xlsx");
		FileInputStream file = new FileInputStream(path);
		@SuppressWarnings("resource")
		Workbook book = new XSSFWorkbook(file);
		Sheet sh = book.getSheet(sheet);
		Row row=sh.getRow(rownum);
		Cell cell=row.createCell(cellnum);
		cell.setCellValue(Text);
		
		
		FileOutputStream write= new FileOutputStream(path);
		book.write(write);
		logger.info("*******************wrote data to excel sheet");
		book.close();
		file.close();
		
	}
	
}

