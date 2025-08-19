package com.section1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Locatorsmintra {
	public static void main(String [] args) throws InterruptedException {
		String expectedUrl="https://www.myntra.com/casual-shirts?rawQuery=casual%20shirts";
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		Thread.sleep(2000);
		driver.get("https://www.myntra.com/?utm_source=dms_google&utm_medium=searchbrand_cpc&utm_campaign=dms_google_searchbrand_cpc_Brand_Search_Misspells_New&gad_source=1&gad_campaignid=20520592287&gbraid=0AAAAADoxBh4RL8Bu7nJYe9nqKeZ7q5EGz&gclid=CjwKCAjw87XBBhBIEiwAxP3_A6vlX6I6h6ZazZHq637wGXuF0YTZVYetRWoxXL47hAi5NwHtfOhYKRoC-58QAvD_BwE");
	      Thread.sleep(2000);
	    WebElement searchbar=driver.findElement(By.className("desktop-searchBar"));
	    searchbar.sendKeys("casual shirts");
	     Thread.sleep(2000);
	     WebElement searchbutton=driver.findElement(By.className("desktop-searchBar"));
	     Thread.sleep(2000);
	     String actualUrl=driver.getCurrentUrl();
	     if(expectedUrl.equals(actualUrl)) {
	    	 System.out.println("mintra product page");}
	     else {
	    	 System.out.println("invalid");
	     }
	     driver.close();
	     }
	   
	      
	}


