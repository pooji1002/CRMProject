package utils;

import java.io.FileInputStream;

import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelData {
	
	String epath = "src\\test\\resources\\testdata\\CRM.xlsx";
	
	
	XSSFSheet sh;
	
	public void loadExcel(String shName) throws Exception {
		FileInputStream fin = new FileInputStream(epath);
		XSSFWorkbook wb = new XSSFWorkbook(fin);
		sh = wb.getSheet(shName);
	}
	
	public int shCount() {
		return sh.getLastRowNum();
	}
	
	public String getStringValue(int row, int cell) {
		return sh.getRow(row).getCell(cell).getStringCellValue();
	}
	
	public String getNumericValue(int row, int cell) {
		int n = (int) sh.getRow(row).getCell(cell).getNumericCellValue();
		return n+"";
	}
	
	
	
	
}
