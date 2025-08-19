package com.section3;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class FetchingColunmMultipleDataFromExcel {
	public static void main(String[]args) throws EncryptedDocumentException, IOException {
		FileInputStream fis=new FileInputStream("./src/test/resources/TestData/Testdata.xlsx");
		Workbook wb=WorkbookFactory.create(fis);
		//int count1 = wb.getSheet("Testingdata").getLastRowNum();
		//for(int i=0; i<count1; i++) {
			//String data = wb.getSheet("Testingdata").getRow(i+1).getCell(1).getStringCellValue();
			//System.out.println(data);
			 
			
			
			
			
	int count2=wb.getSheet("Testingdata").getRow(1).getLastCellNum();
	for(int i1=1; i1<count2; i1++) {
		String datas = wb.getSheet("Testingdata").getRow(1).getCell(i1).getStringCellValue();
		System.out.println(datas);
		 
		}
	}
	

	}
