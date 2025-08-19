package com.section2;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class ScrollWindowopreation1 {
	public static void main(String []args) {
		WebDriver driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://www.myntra.com/?utm_source=dms_google&utm_medium=dms_searchbrand_cpc&utm_campaign=dms_google_searchbrand_cpc_Search_Brand_Myntra_Brand_India_BM_TROAS_SOK_New&gad_source=1&gad_campaignid=20443628324&gbraid=0AAAAADoxBh4355G0Nyu9l8OxrrcucWdAf&gclid=EAIaIQobChMI3eHX_pX4jQMVsdEWBR0DGhzUEAAYASAAEgKVi_D_BwE");
		driver.findElement(By.xpath("//input[@class='desktop-searchBar']")).sendKeys("hand bag",Keys.ENTER);
		WebElement ele=driver.findElement(By.xpath("//p[text()=' CUSTOMER POLICIES ']"));
		Actions act=new Actions(driver);
		act.scrollToElement(ele).perform();
		
		
		
	}

}
