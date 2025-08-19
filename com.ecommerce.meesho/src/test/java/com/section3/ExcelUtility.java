package com.section3;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;

import com.Actitime.genericlibrary.ExcelUtilities;

public class ExcelUtility {
	public static void main(String[]args) throws EncryptedDocumentException, IOException {
		ExcelUtilities e=new ExcelUtilities();
		Object data = e.readDataFromExcel("Testdata", 2, 3);
		System.out.println(data);
	}

}
