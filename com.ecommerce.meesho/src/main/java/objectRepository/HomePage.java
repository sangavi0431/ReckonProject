package objectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.Actitime.genericlibrary.SeleniumUtilities;

//declaration
public class HomePage {
	@FindBy(xpath="") private WebElement profileicon;
	
	@FindBy(linkText="") private WebElement signout;
	
	@FindBy(linkText="") private WebElement cal;
	
	@FindBy(xpath="") private WebElement leadselement;
	
	

	//initialization
	public HomePage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
	
	public WebElement getProfileIcon() {
		return profileicon;
		
	}

	public WebElement getSignout() {
		return signout;
	}
	
	public WebElement getProfileicon() {
		return profileicon;
	}

	public WebElement getCal() {
		return cal;
	}

	public WebElement getLeadselement() {
		return leadselement;
	}

		
	
	
	//buisness logic
	public void signout(WebDriver driver) {
	SeleniumUtilities s=new SeleniumUtilities();
	HomePage hp=new HomePage(driver);
	WebElement address=hp.getProfileIcon();
	s.moveToElement(driver,address);
	hp.getSignout().click();
	}
	
	public void cilckonLeads(WebDriver driver) {
		HomePage hp=new HomePage(driver);
		hp.getLeadselement().click();
	}
	
	public void clickonCalender(WebDriver driver) {
		HomePage hp=new HomePage(driver);
		hp.getCal().click();
	}
	
	
	
	
	
	
	
} 