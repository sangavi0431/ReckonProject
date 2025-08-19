package com.section2;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Calendar;
import java.util.Date;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class AlertPopup2 {
	public static void main(String[]args) throws IOException {
		WebDriver driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.manage().window().maximize();
		String expectedMsg="Enter a comment.";
		driver.get("https://demoapps.qspiders.com/ui?scenario=1");
		driver.findElement(By.xpath("//section[text()='Popups']")).click();
		driver.findElement(By.xpath("//section[text()='Javascript']")).click();
		driver.findElement(By.xpath("//a[text()='Prompt']")).click();
		driver.findElement(By.xpath("//td[text()='SAMSUNG Galaxy']/../td/input")).click();
		driver.findElement(By.xpath("//button[text()='Delete']")).click();
		
		Alert al=driver.switchTo().alert();
		al.sendKeys("deleted");
		String actualmsg=al.getText();
		al.accept();;
		
		if(actualmsg.contains(expectedMsg)) {
			System.out.println("is diaplayed");}
			else
				System.out.println("not displayed");
		}		
		Calendar cal=Calendar.getInstance();
		Date d=cal.getTime();
		SimpleDateFormat sdf=new  SimpleDateFormat("dd-MM-YYYY hh-mm-ss");
	    String dateTimeStamp=sdf.format(d);
	  
	    TakesScreenshot ts=(TakesScreenshot)driver;
	    File src=ts.getScreenshotAs(OutputType.FILE);
	    File dest=new File(".\\screenshotSEC2\\image-"+dateTimeStamp+".png");
	    Files.copy(src, dest);
	    

}

