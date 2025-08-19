package com.testNgScripts;

import org.testng.annotations.Test;

import com.Actitime.genericlibrary.BaseClass;

import objectRepository.HomePage;

public class VTigerPractice extends BaseClass {
	@Test
	public void practice() {
		HomePage hp=new HomePage(driver);
		hp.clickonCalender(driver);
		
	}
	  
	

}