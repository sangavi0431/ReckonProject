package com.section2;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class DropDownHandle {
	public static void main(String[]args) throws InterruptedException {
		WebDriver driver= new ChromeDriver();
		driver.get("");
		driver.manage().window().maximize();
		Thread.sleep(2000);
	}
}
