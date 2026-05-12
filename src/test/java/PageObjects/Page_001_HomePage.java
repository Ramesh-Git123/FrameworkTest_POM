package PageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class Page_001_HomePage extends BasePage{
	
	
	//Scenario of whole framework
	/*
	1.Home page:My account>Register 
	2.Register page:My account>Register>form submit
	3.Login page:My account>Login link>login credential
	4.Login page DDT:(Pre-requisition)
	   1.Create CLASS (DataProvidersDemo) in Utility package for exel data
	   2.Create CLASS (ExcelUtilities) in Utility package for excel data
	   3.Create excel file (TestData>testdata.xlsx) in Utility package for excel data
	 */
	
	//1.Constructor(own)
	public Page_001_HomePage(WebDriver driver)
	{
		super(driver);
	}
	
	//2.Locator
	@FindBy(xpath="//span[normalize-space()='My Account']")
	WebElement linkOfMyAccount;
	
	@FindBy(xpath="//a[normalize-space()='Register']")
	WebElement linkOfRegistration;
	
	@FindBy(xpath="//a[text()='Login']") //not require in this page (Registration)
	WebElement linkOfLogin;
	
	//3.Method-Actions
	public void clickOnMyAccount()
	{
		linkOfMyAccount.click();
	}
	
	public void clickOnRegister()
	{
		linkOfRegistration.click();
	}
	
	public void clickOnLogin()  //not require in this page (Registration)
	{
		linkOfLogin.click();
	}

}
