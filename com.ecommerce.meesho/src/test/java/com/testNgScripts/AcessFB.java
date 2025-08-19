package com.testNgScripts;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class AcessFB{
	@Test
	public void VerifyTitle() throws InterruptedException {
		String expectedTitle="Facebook8– log in or sign up";
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.facebook.com/");
		String actualTitle=driver.getTitle();
		// Assert.assertEquals(expectedTitle, actualTitle);
		//Assert.assertNotEquals(expectedTitle, actualTitle);
		SoftAssert s=new SoftAssert();
		s.assertEquals(expectedTitle, actualTitle);
		Thread.sleep(2000);
		driver.close();
		s.assertAll();
		}
	}


