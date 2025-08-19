package com.section2;

import java.io.File;
import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import com.google.common.io.Files;

public class MouseActions6 {
	public static void main(String[]args) throws IOException {
		WebDriver driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.manage().window().maximize();
		driver.get("https://www.flipkart.com/");
		driver.findElement(By.xpath("//input[@class='Pke_EE']")).sendKeys(("iphone 16"),Keys.ENTER);
		WebElement plp=driver.findElement(By.xpath("//div[text()='Apple iPhone 16 (Teal, 128 GB)']"));
		if(plp.isDisplayed())
			System.out.println("product page is displayed");
		else
			System.out.println("not dispayed");
		WebElement leftNode=driver.findElement(By.xpath("//div[@class='iToJ4v Kaqq1s']/div"));
		WebElement rightNode=driver.findElement(By.xpath("//div[@class='iToJ4v D0puJn']/div"));
		Actions act=new Actions(driver);
		act.dragAndDropBy(leftNode, 50, 0).perform();;
		act.dragAndDropBy(rightNode, -10, 0).perform();
		TakesScreenshot ts=(TakesScreenshot)driver;
		  File src=ts.getScreenshotAs(OutputType.FILE);
		    File dest=new File("C:\\Users\\ELCOT\\Desktop\\com.ecommerce.meesho\\screenshotSEC2\\flipkartpricefilter.jpg");
		    Files.copy(src, dest);
				
		
		
	}

}
