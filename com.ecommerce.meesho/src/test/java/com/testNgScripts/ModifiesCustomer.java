package com.testNgScripts;

import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.Test;

public class ModifiesCustomer {
	@Test(priority=2)
	public void getCustomer() {
	Reporter.log("customer created",true);	
}

	@Test(invocationCount=3,priority=1)
	public void getDelete() {
		Reporter.log("DELETED",true);
		Assert.fail();
}
	@Test
	public void getModified() {
		Reporter.log("MODIFIED",true);
}
	@Test
	public void getupdate() {
 Reporter.log("UPDATED",true);
	}

}
