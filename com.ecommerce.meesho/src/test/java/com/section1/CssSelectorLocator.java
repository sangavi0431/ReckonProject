package com.section1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class CssSelectorLocator {
	public static void main(String []args) throws InterruptedException {
		String expectedUrl="https://opensource-demo.orangehrmlive.com/web/index.php/admin/viewSystemUsers";
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		Thread.sleep(2000);
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		Thread.sleep(4000);
		WebElement username=driver.findElement(By.cssSelector("input[name='username']"));
		username.sendKeys("Admin");
		//driver.findElement(By.cssSelector("input[name='username']")).sendKeys("Admin");                                              
		Thread.sleep(1000);
		WebElement password=driver.findElement(By.cssSelector("input[type='password']"));
		password.sendKeys("admin123");
		password.submit();
		Thread.sleep(4000);
		WebElement admin=driver.findElement(By.cssSelector("a[href='/web/index.php/admin/viewAdminModule\']"))	;
		admin.click();
	Thread.sleep(2000);
	String actualUrl=driver.getCurrentUrl();
	if(expectedUrl.equals(actualUrl)){
		System.out.println("loaded");
			
		}
	else {
		System.out.println("invalid");
	}
	driver.quit();	
	}

}
