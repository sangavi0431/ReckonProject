package com.section1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Locatorsflipcart {
     public static void main(String [] args) throws InterruptedException {
    	 String expectedtitle="Iphone 16- Buy Products Online at Best Price in India - All Categories | Flipkart.com";    	 
    	 WebDriver driver=new ChromeDriver();
    	  Thread.sleep(2000);
    	 driver.get("https://www.flipkart.com/");
    	 Thread.sleep(2000);
    	 WebElement searchbar=driver.findElement(By.className("Pke_EE"));
    	searchbar.sendKeys("iphone 16");
    	Thread.sleep(2000);
    	WebElement searchbutton=driver.findElement(By.className("_2iLD__"));
    	searchbutton.click();
    	Thread.sleep(2000);
    	String actualtitle=driver.getTitle();
    	if(expectedtitle.equals(actualtitle)) {
    		System.out.println("flipcart product page");}
    	else {
    		System.out.println("invalid title");
    	}
    	driver.close();
    	}
    	
     }

