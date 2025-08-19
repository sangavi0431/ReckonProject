package com.section3;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ExcalUppdation {
	public static void main(String[]args) throws EncryptedDocumentException, IOException {
		FileInputStream fis=new FileInputStream("./src/test/resources/TestData/Testdata.xlsx");
		Workbook wb=WorkbookFactory.create(fis);
		wb.getSheet("Testdata").getRow(2).getCell(3).setCellValue("married");
		FileOutputStream fos=new FileOutputStream("./src/test/resources/TestData/Testdata.xlsx");
		wb.write(fos);
		wb.close();
	}

}
