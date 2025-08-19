package com.Actitime.genericlibrary;

import java.io.FileInputStream;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
/**
 * @author sangavi
 * This class is a generic class which is used to read and update data from excel.
 */

public class ExcelUtilities {
	/**
	 * This method is a generic method which is used to read data from excel sheet.
	 * @param sheet
	 * @param row
	 * @param cell
	 * @return
	 * @throws EncryptedDocumentException
	 * @throws IOException
	 */
	public String readDataFromExcel(String sheet,int row,int cell) throws EncryptedDocumentException, IOException {
		FileInputStream fis=new FileInputStream(ipathconstant.Excelpath);
		Workbook Wb=WorkbookFactory.create(fis);
		String data=Wb.getSheet(sheet).getRow(row).getCell(cell).getStringCellValue();
		return data;
		  
	}
	/**
	 * This method is a generic method wwhich is uused to read data from excel sheet by using numeric value.
	 * @param sheet
	 * @param row
	 * @param cell
	 * @return
	 * @throws EncryptedDocumentException
	 * @throws IOException
	 */
		public double readDataFromExcelNumeric(String sheet,int row,int cell) throws EncryptedDocumentException, IOException {
			FileInputStream fis=new FileInputStream(ipathconstant.Excelpath);
			Workbook Wb=WorkbookFactory.create(fis);
			double data=Wb.getSheet(sheet).getRow(row).getCell(cell).getNumericCellValue();
			return data;
		
	
		
		
	
	}
}
