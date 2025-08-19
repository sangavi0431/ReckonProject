package com.section2;

import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Calendar;
import java.util.Date;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class CalendarPopup1 {
	public static void main(String[]args) {
		WebDriver driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.manage().window().maximize();
		driver.get("https://demoapps.qspiders.com/ui?scenario=1");
		driver.findElement(By.xpath("//section[text()='Date & Time Picker']")).click();
		driver.findElement(By.xpath("//section[text()='Date Picker']")).click();
		WebElement calele=driver.findElement(By.xpath("//input[@placeholder='Select A Date']"));
		Calendar cal=Calendar.getInstance();
		cal.add(Calendar.DAY_OF_MONTH,10);
		Date d=cal.getTime();
		SimpleDateFormat sdf=new SimpleDateFormat("dd/MM/YYYY");
		String dateStamp=sdf.format(d);
		calele.sendKeys(dateStamp);
		
		
		
		
		

}}
