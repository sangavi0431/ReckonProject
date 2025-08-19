package com.section3;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import com.Actitime.genericlibrary.FileUtility;

public class TestDataDriven3 {
	public static void main(String[]args) throws IOException {
		WebDriver driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.manage().window().maximize();
		FileUtility F=new FileUtility();
		String URL=F.readDataFromPropertyFile("url");
		String US=F.readDataFromPropertyFile("username");
		String PS=F.readDataFromPropertyFile("password");
		driver.get(URL);
	}

}
