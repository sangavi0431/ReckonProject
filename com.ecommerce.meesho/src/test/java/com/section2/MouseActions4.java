package com.section2;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class MouseActions4 {
	public static void main(String[]args) {
		WebDriver driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.manage().window().maximize();
		driver.get("https://demoapps.qspiders.com/ui?scenario=1");
		driver.findElement(By.xpath("//section[text()='Button']")).click();
		driver.findElement(By.xpath("//a[text()='Right Click']")).click();
		WebElement rightclick=driver.findElement(By.xpath("//button[text()='Right Click']"));
		Actions act=new Actions(driver);
		act.contextClick(rightclick).perform();
		driver.findElement(By.xpath("//div[text()='Yes']")).click();
		WebElement SelectYes= driver.findElement(By.xpath("//span[text()='You selected \"Yes\"']"));
		if(SelectYes.isDisplayed())
			System.out.println("you selected yes is displayed");
		else
			System.out.println("not displayed");
		
	
	}

}
