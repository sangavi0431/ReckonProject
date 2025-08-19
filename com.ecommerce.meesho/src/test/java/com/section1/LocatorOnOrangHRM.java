package com.section1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class LocatorOnOrangHRM {
	public static void main(String []args) throws InterruptedException {
		String expectedUrl="https://opensource-demo.orangehrmlive.com/web/index.php/dashboard/index";
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		Thread.sleep(2000);
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		Thread.sleep(4000);
		WebElement username=driver.findElement(By.name("username"));
		username.sendKeys("Admin");
		WebElement password=driver.findElement(By.name("password"));
		password.sendKeys("admin123");
		//password.submit();
		WebElement loginbutton=driver.findElement(By.tagName("button"));
		loginbutton.click();
		String actualUrl=driver.getCurrentUrl();
		if(expectedUrl.equals(actualUrl)){
			System.out.println("loaded");
				
			}
		else {
			System.out.println("invalid");
		}
		
		
		
	}

}
