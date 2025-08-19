package com.section2;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Calendar;
import java.util.Date;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import com.google.common.io.Files;

public class CalendarPopup2 {
	public static void main(String[]args) throws InterruptedException, IOException {
		WebDriver driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.manage().window().maximize();
		driver.get("https://demoapps.qspiders.com/ui?scenario=1");
		driver.findElement(By.xpath("//section[text()='Date & Time Picker']")).click();
		driver.findElement(By.xpath("//section[text()='Time Picker']")).click();
		driver.findElement(By.xpath("//a[text()='Time Picker Clock']")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//input[@value='12:00 AM']")).click();
		Thread.sleep(2000);
		WebElement clkPointer1=driver.findElement(By.xpath("//div[contains(@class,'MuiClockPointer-thumb')]"));
		WebElement clkPointer2=driver.findElement(By.xpath("//span[text()='4']"));
		Actions act=new Actions(driver);
		act.dragAndDrop(clkPointer1, clkPointer2).perform();
		Thread.sleep(2000);
		WebElement clkPointermin=driver.findElement(By.xpath("//span[text()='25']"));
		act.dragAndDrop(clkPointer1, clkPointermin).perform();
		driver.findElement(By.xpath("//span[text()='PM']")).click();
		driver.findElement(By.xpath("//button[text()='OK']")).click();
		
		Calendar cal=Calendar.getInstance();
		Date d=cal.getTime();
		SimpleDateFormat sdf=new  SimpleDateFormat("dd-MM-YYYY hh-mm-ss");
	    String dateTimeStamp=sdf.format(d);
	    
		TakesScreenshot ts =(TakesScreenshot)driver;
		File src=ts.getScreenshotAs(OutputType.FILE);
		File dest=new File(".\\screenshotSEC2\\image-"+dateTimeStamp+".png");
		Files.copy(src, dest);

		
		
	}

}
