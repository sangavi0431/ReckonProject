package com.section3;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class TestDataDriven1 {
	public static void main(String[]args) throws IOException {
		FileInputStream fis =new FileInputStream("./src/test/resources/TestData/Commondata.property");
		Properties p=new Properties();
		p.load(fis);
		String URL=p.getProperty("url");
		String UN=p.getProperty("username");
		String Browser=p.getProperty("browser");
		String PS=p.getProperty("password");
		System.out.println(URL);
		System.out.println(UN);
		System.out.println(Browser);
		System.out.println(PS);
		
		
		
	}

}
