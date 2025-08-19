package com.pomScripts;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import objectRepository.FbLoginPage;

public class FbLoginUtilzation {
	@Test
	public void Fok() {
			WebDriver driver = new ChromeDriver();
			driver.manage().window().maximize();
			driver.get("https://www.facebook.com/");
				FbLoginPage f=new FbLoginPage(driver);
				WebElement ele=f.getUntxt();
				driver.navigate().refresh();
				ele.sendKeys("san@gmail.com");
	}

}
