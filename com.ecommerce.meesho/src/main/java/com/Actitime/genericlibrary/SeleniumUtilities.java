package com.Actitime.genericlibrary;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
/**
 * @author sangavi
 * this class is a generic class which is used to perform all the seleneium utilities.
 */
public class SeleniumUtilities {
	/**
	 * this method is a generic method usedto maximize  the browser.
	 * @param driver
	 */
	public void maximizeBrowser(WebDriver driver) {
		driver.manage().window().maximize();
	}
	/**
	 * this method is a generic method used for implicitwait.
	 * @param driver
	 */
	public void implicitwait(WebDriver driver) {
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
	}
	public void moveToElement(WebDriver driver,WebElement address) {
		Actions act=new Actions(driver);
		act.moveToElement(address).perform();
	}
	public void closeBrowser(WebDriver driver) {
		driver.quit();
	}
}
