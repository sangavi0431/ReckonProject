package com.section3;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class TestDataDriven2 {
	public static void main(String[]args) throws IOException, InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.manage().window().maximize();
		FileInputStream fis=new FileInputStream("./src/test/resources/TestData/Commondata.property");
	    Properties p=new Properties();
	    p.load(fis);
	   String URL=p.getProperty("url");
	   String US=p.getProperty("username");
	   String PS=p.getProperty("password");
	   String Browser=p.getProperty("browser");
	   driver.get(URL);
	   driver.findElement(By.xpath("//input[@id='username']")).sendKeys(US);
       Thread.sleep(2000);
       driver.findElement(By.xpath("//input[@id='username']")).sendKeys(PS);
       Thread.sleep(2000);
       driver.findElement(By.xpath("//input[@id='username']")).sendKeys(Browser);
}
}