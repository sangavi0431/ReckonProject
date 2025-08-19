package objectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class FbLoginPage {
	//decleration
	@FindBy(id="email") private WebElement untxt;
	
	@FindBy(id="pass") private WebElement pwdtxt;
	
	@FindBy(name="login") private WebElement lgbtn;
	
	@FindBy(linkText="Forgotten password") private WebElement frglnk;
	
	//initialization
	public FbLoginPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
	
	//utilization		

	public WebElement getUntxt() {
		return untxt;
	}

	public WebElement getPwdtxt() {
		return pwdtxt;
	}

	public WebElement getLgbtn() {
		return lgbtn;
	}

	public WebElement getFrglnk() {
		return frglnk;
	}
	
	
	

}
