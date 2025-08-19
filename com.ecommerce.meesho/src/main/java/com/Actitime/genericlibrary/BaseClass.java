package com.Actitime.genericlibrary;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Reporter;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import objectRepository.HomePage;

public class BaseClass {
	public static WebDriver driver;
	FileUtility f=new FileUtility();
	SeleniumUtilities s=new SeleniumUtilities();
	@BeforeSuite
	public void connetDataBase() {
		Reporter.log("databas created",true);
	}
	@BeforeTest
	@Parameters("browser")
	public void launchingBrowser(@Optional("chrome") String BROWSER) throws IOException {
		if (BROWSER.equals("chrome")) {
			driver=new ChromeDriver();
				} 
		else if (BROWSER.equals("firefox")) {
			driver=new FirefoxDriver();
		} else if (BROWSER.equals("edge")) {
			driver=new EdgeDriver();
		
		} else {
            driver=new ChromeDriver();
		}
		SeleniumUtilities s =new SeleniumUtilities();
		s.maximizeBrowser(driver);
		s.implicitwait(driver);
		String URL = f.readDataFromPropertyFile("url");	
		driver.get(URL);
		Reporter.log("browser launched",true);
	}
	@BeforeMethod
	public void loginPage() throws IOException {
		String UN=f.readDataFromPropertyFile("username");
		driver.findElement(By.id("username")).sendKeys(UN);
		String PWD=f.readDataFromPropertyFile("password");
		driver.findElement(By.name("pwd")).sendKeys(PWD,Keys.ENTER);
		
	}
	@AfterMethod
	   public void logutpage() {
		  HomePage hp=new HomePage(driver);
		 hp.signout(driver);
	}
	@AfterTest
	public void closebrowser() {
		 s.closeBrowser(driver);
	}
	@AfterSuite
	public void disconnectDatabase() {
		Reporter.log("database disconnected",true);
	}
	   

}
