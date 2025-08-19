package objectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class OrganizationPage {
	//decleration
	@FindBy(xpath="") private WebElement plusicon;
	
	@FindBy(id="") private WebElement orgname;
	
	@FindBy(name="") private WebElement billaddress;
	
	@FindBy(id="") private WebElement billState;
	
	@FindBy(id="") private WebElement billcountry;
	
	@FindBy(id="") private WebElement phone;
	
	@FindBy(name="") private WebElement savebtn;
	
	@FindBy(xpath="") private WebElement cancelbtn;

	//initializaton
	public OrganizationPage(WebDriver driver) {
		PageFactory.initElements(driver, this);	
    }

	public WebElement getPlusicon() {
		return plusicon;
	}

	public WebElement getOrgname() {
		return orgname;
	}

	public WebElement getBilladdress() {
		return billaddress;
	}

	public WebElement getBillState() {
		return billState;
	}

	public WebElement getBillcountry() {
		return billcountry;
	}

	public WebElement getPhone() {
		return phone;
	}

	public WebElement getSavebtn() {
		return savebtn;
	}

	public WebElement getCancelbtn() {
		return cancelbtn;
	}
//buisness logic	



}