package com.section2;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class MouseActions5 {
	public static void main(String[]args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.manage().window().maximize();
		driver.get("https://demoapps.qspiders.com/ui?scenario=1");
		driver.findElement(By.xpath("//section[text()='Button']")).click();
		driver.findElement(By.xpath("//a[text()='Double Click']")).click();
		Thread.sleep(2000);
		WebElement noButton=driver.findElement(By.xpath("//button[text()='No']"));
		Actions act=new Actions(driver);
		act.doubleClick(noButton).perform();
		WebElement resultmsg=driver.findElement(By.xpath("//span[text()='You selected \"No\"']"));
		if(resultmsg.isDisplayed())
			System.out.println("you selected no is displayed");
		else
			System.out.println("not displayed");
		
		
	}

}
