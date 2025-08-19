package com.testNgScripts;

import org.openqa.selenium.By;
import org.testng.Reporter;
import org.testng.annotations.Test;


import com.Actitime.genericlibrary.BaseClass;

public class BaseClassUtilization extends BaseClass  {
	@Test
	public void clickOnTask() throws InterruptedException {
		driver.findElement(By.xpath("//div[text()='Tasks']")).click();
		Thread.sleep(4000);
        Reporter.log("task is clicked",true);
		
	}
	@Test
	public void clicOnUser() throws InterruptedException {
		driver.findElement(By.xpath("//div[text()='Users']")).click();
		Thread.sleep(2000);
		Reporter.log("user clicked",true);
	}

}
