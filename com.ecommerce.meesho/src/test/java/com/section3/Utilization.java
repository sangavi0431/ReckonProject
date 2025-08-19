package com.section3;

import java.io.IOException;

import com.Actitime.genericlibrary.FileUtility;

public class Utilization {
	public static void main(String[]args) throws IOException {
		FileUtility F=new FileUtility();
		String URL=F.readDataFromPropertyFile("url");
		System.out.println(URL);
		String PS=F.readDataFromPropertyFile("password");
		System.out.println(PS);
		String BS=F.readDataFromPropertyFile("browser");
		System.out.println(BS);
		
		
		
	}

}
