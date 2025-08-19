package com.section1;

import org.openqa.selenium.Dimension;
import org.openqa.selenium.Point;
import org.openqa.selenium.chrome.ChromeDriver;

public class LaunchingBrowser {
	public  static void main(String [] args)throws InterruptedException
	{
     ChromeDriver driver=new ChromeDriver();
     Thread.sleep(2000);
     driver.manage().window().maximize();
     Thread.sleep(2000);
     driver.get("https://WWW.facebook.com/");
     Thread.sleep(2000);
     driver.navigate().to("https://www.instagram.com/accounts/login/?hl=en");
     Thread.sleep(2000);
     driver.navigate().back();
     Thread.sleep(2000);
     driver.manage().window().setSize(new Dimension(400,600));
     Thread.sleep(2000);
     driver.navigate().refresh();
     Thread.sleep(2000);
     driver.navigate().forward();
     Thread.sleep(2000);
     driver.manage().window().maximize();
     
	}}
     



