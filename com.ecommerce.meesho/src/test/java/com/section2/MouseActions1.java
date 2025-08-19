package com.section2;

import java.io.File;
import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import com.google.common.io.Files;

public class MouseActions1 {
	public static void main(String[]args) throws IOException, InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.manage().window().maximize();
		driver.get("https://demoapps.qspiders.com/ui?scenario=1");
		driver.findElement(By.xpath("//section[text()='Mouse Actions']")).click();
		driver.findElement(By.xpath("//section[text()='Click & Hold']")).click();
	    WebElement circle=driver.findElement(By.xpath("//div[@id='circle']"));
	    Actions act=new Actions(driver);
	    act.clickAndHold(circle).perform();
	    Thread.sleep(2000);
	    TakesScreenshot ts=(TakesScreenshot)driver;
	    File src=ts.getScreenshotAs(OutputType.FILE);
	    File dest=new File("C:\\Users\\ELCOT\\Desktop\\com.ecommerce.meesho\\screenshotSEC2\\circle.jpg");
	    Files.copy(src, dest);
	    

	}
	}
