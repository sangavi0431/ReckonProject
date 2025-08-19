package com.section2;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Calendar;
import java.util.Date;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import com.google.common.io.Files;

public class HandlingFrames2 {
	public static void main(String[]args) throws InterruptedException, IOException {
		WebDriver driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.manage().window().maximize();
		driver.get("https://demoapps.qspiders.com/ui?scenario=1");
		driver.findElement(By.xpath("//section[text()='Scroll']")).click();
		driver.findElement(By.xpath("//section[@class='ps-3']")).click();
		driver.findElement(By.xpath("//section[text()='Within The Frame']")).click();
		driver.findElement(By.xpath("//a[text()='Horizontal']")).click();
	    Thread.sleep(2000);
	    driver.switchTo().frame(0);
	    Thread.sleep(2000);
	    
	    JavascriptExecutor js =(JavascriptExecutor)driver;
	    js.executeScript("window.scrollBy(1000,0");
	    
	    Calendar cal= Calendar.getInstance();
	    Date d=cal.getTime();
	    SimpleDateFormat sdf=new  SimpleDateFormat("dd-MM-YY hh-mm-ss");
	    String dateTimeStamp=sdf.format(d);
	    
	    TakesScreenshot ts=(TakesScreenshot)driver;
	    File src=ts.getScreenshotAs(OutputType.FILE);
	    File dest=new File(".\\screenshotSEC2\\image-"+dateTimeStamp+".png");
	    Files.copy(src, dest);
	    
	    
	    
	    
	}

}
