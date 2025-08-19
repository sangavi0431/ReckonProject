package com.section1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class DemoAppinMethd {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		Thread.sleep(2000);
		driver.get("https://demoapps.qspiders.com/ui");
		Thread.sleep(5000);
		driver.findElement(By.xpath("//section[text()='Check Box']")).click();
		Thread.sleep(2000);
		WebElement email=driver.findElement(By.xpath("//input[@id='domain_a']"));
		Thread.sleep(2000);
		WebElement shoes=driver.findElement(By.xpath("//input[@id='mode_b']"));
		Thread.sleep(2000);
		WebElement rstp=driver.findElement(By.xpath("//input[@id='mode_e']"));
		Thread.sleep(2000);
		if(email.isSelected() && shoes.isSelected() && rstp.isSelected() )
			System.out.println("All check box is selected");
			else
				System.out.println("All checkbox is not selected");
	
				
		
	}

}
