package com.section2;

import java.time.Duration; 
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class MouseActions7 {
	public static void main(String[]args) {
		WebDriver driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.manage().window().maximize();
		driver.get("https://www.flipkart.com/");
		WebElement element1=driver.findElement(By.xpath("//span[text()='Home & Furniture']"));
		Actions act=new Actions(driver);
		act.moveToElement(element1).perform();
		WebElement element2=driver.findElement(By.xpath("//a[text()='Kitchen & Dining']"));
		act.moveToElement(element2).perform();
		List<WebElement> allOptions=driver.findElements(By.xpath("//a[@class='_3490ry']"));
		for(WebElement option:allOptions) {
			String options=option.getText();
			if(options.startsWith("B"))
				System.out.println(options);                  
                
		}
		
		
	}

}
