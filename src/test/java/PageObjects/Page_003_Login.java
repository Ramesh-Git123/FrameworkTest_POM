package PageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class Page_003_Login extends BasePage{
	
	//1.Constructor
	public Page_003_Login(WebDriver driver)
	{
		super(driver);
	}
	
	//2.Locator
	@FindBy(xpath="//input[@id='input-email']")
	WebElement emailaddress;
	
	@FindBy(xpath="//input[@id='input-password']")
	WebElement password;
	
	@FindBy(xpath="//input[@value = 'Login']")
	WebElement loginBtn;
	
	@FindBy(xpath="//h2[text()='My Account']")
	WebElement HeadingMsg;
	
	@FindBy(xpath="//a[text()='Logout'][@class='list-group-item']")
	WebElement linkLogout;
	
	
	
	//3.Method-Actions
	public void setEmail(String email)
	{
		emailaddress.sendKeys(email);
	}
	
	public void setPassword(String pwd)
	{
		password.sendKeys(pwd);
	}
	
	public void clickLoginBtn()
	{
		loginBtn.click();
	}
	
	//My Account
	public boolean myAccountExist()
	{
		try
		{
		   return (HeadingMsg.isDisplayed());
		}
		catch(Exception e)
		{
			return false;
		}
	}
	
	public void clickLogout()
	{
		linkLogout.click();
	}

}
