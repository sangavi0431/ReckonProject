package com.testNgScripts;

import org.testng.Reporter;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Anotations {
	@BeforeSuite
	public void connectToDatabase() {
		Reporter.log("DataBase connected successfully",true);
		}
@BeforeTest
public void launchBrowser() {
	Reporter.log("Browser launched succesfully",true);
}
@BeforeMethod
public void loginBrowser() {
	Reporter.log("browser login succesfully",true);
}
@Test
public void createCustomer() {
	Reporter.log("customer is created",true);
}
@AfterMethod
public void logoutBrowser() {
	Reporter.log("logout sucessfull",true);
}
@AfterTest
 public void closeBrowser() {
	Reporter.log("browser is  closed sucessfully",true);
}
@AfterSuite
public void disconectFromDatabase() {
	Reporter.log("database disconnected",true);
}
}
