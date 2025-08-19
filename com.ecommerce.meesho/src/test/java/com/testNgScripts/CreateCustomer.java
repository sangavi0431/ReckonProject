package com.testNgScripts;

import org.openqa.selenium.By;
import org.testng.annotations.Test;

public class CreateCustomer extends ListernerImplementation {
	@Test
	public void getCustomer() {
		driver.get("http://online.actitime.com/student33");
		driver.findElement(By.xpath("//div[text()='Tasks']")).click();
		driver.findElement(By.xpath("//div[@class='addNewButton']")).click();
		driver.findElement(By.xpath("//div[.='New Customer']")).click();
		driver.findElement(By.xpath("inputFieldWithPlaceholder newNameField inputNameField")).sendKeys("sann");
		driver.findElement(By.xpath("//div[@class='greyButton cancelBtn']")).click();
		driver.switchTo().alert().accept();
	}}