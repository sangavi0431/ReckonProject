package com.section2;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class MouseActions2 {
	public static void main(String[]args) throws IOException, InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.manage().window().maximize();
		driver.get("https://demoapps.qspiders.com/ui?scenario=1");
		driver.findElement(By.xpath("//section[text()='Mouse Actions']")).click();
		driver.findElement(By.xpath("//section[text()='Drag & Drop']")).click();
		driver.findElement(By.xpath("//a[text()='Drag Position']")).click();
		
		WebElement Mobilecharger= driver.findElement(By.xpath("//div[text()='Mobile Charger']"));
		WebElement MobileCover= driver.findElement(By.xpath("//div[text()='Mobile Cover']"));
		WebElement laptopcharger = driver.findElement(By.xpath("//div[text()='Laptop Charger']"));
		WebElement laptopCover= driver.findElement(By.xpath("//div[text()='Laptop Cover']"));
		WebElement Mobileaccess= driver.findElement(By.xpath("//div[text()='Mobile Accessories']/.."));
		WebElement laptopaccess= driver.findElement(By.xpath("//div[text()='Laptop Accessories']/.."));
	
	    Actions act=new Actions(driver);
		act.dragAndDrop(Mobilecharger, Mobileaccess).perform();
		act.dragAndDrop(MobileCover, Mobileaccess).perform();
		act.dragAndDrop(laptopcharger, laptopaccess).perform();
		act.dragAndDrop(laptopCover, laptopaccess).perform();
		
		

}}
