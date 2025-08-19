package com.section2;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class MouseActions3 {
		public static void main(String []args) {
			WebDriver driver=new ChromeDriver();
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
			driver.manage().window().maximize();
			driver.get("https://demoapps.qspiders.com/ui?scenario=1");
			driver.findElement(By.xpath("//section[text()='Mouse Actions']")).click();
			driver.findElement(By.xpath("//section[text()='Drag & Drop']")).click();
			WebElement Drageme=driver.findElement(By.xpath("//div[text()='Drag Me']"));
			Actions act=new Actions(driver);
			act.dragAndDropBy(Drageme, 100,  200).perform();
			
			
		}
}
