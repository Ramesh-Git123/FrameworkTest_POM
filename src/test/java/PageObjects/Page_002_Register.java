package PageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class Page_002_Register extends BasePage {
	
	//1.Consructor
	public Page_002_Register(WebDriver driver)
	{
		super(driver);
	}
	
	//2.Locator
	@FindBy(xpath="//input[@id='input-firstname']")
	WebElement xpathfirstName;
	
	@FindBy(xpath="//input[@id='input-lastname']")
	WebElement xpathLastName;
	
	@FindBy(xpath="//input[@id='input-email']")
	WebElement xpathEmail;
	
	@FindBy(xpath="//input[@id='input-telephone']")
	WebElement xpathTelephone;
	
	@FindBy(xpath="//input[@id='input-password']")
	WebElement xpathPassword;
	
	@FindBy(xpath="//input[@id='input-confirm']")
	WebElement xpathConfPassword;
	
	@FindBy(xpath="//input[@name='agree']")
	WebElement xpathCheckbox;
	
	@FindBy(xpath="//input[@type='submit']")
	WebElement xpathContinueBtn;
	
	@FindBy(xpath = "//h1[normalize-space()='Your Account Has Been Created!']")
	WebElement msgConfirmation;
	
	
	
	
	//3.Method-Actions
	public void clickFirstName(String fname)
	{
		xpathfirstName.sendKeys(fname);
	}
	
	public void clickLastName(String lname)
	{
		xpathLastName.sendKeys(lname);
	}
	
	public void clickEmail(String email)
	{
		xpathEmail.sendKeys(email);  // ---change email
		
	}
	
	public void clickTelephone(String tel)
	{
		xpathTelephone.sendKeys(tel);
	}
	
	public void clickPassword(String pwd)
	{
		xpathPassword.sendKeys(pwd);
	}
	
	public void clickConfimPassword(String pwd) throws InterruptedException
	{
		Thread.sleep(3000);
		xpathConfPassword.sendKeys(pwd);
	}
	
	public void clickCheckbox()
	{
		xpathCheckbox.click();
	}
	
	public void clickContinueBtn()
	{
		xpathContinueBtn.click();
	}
	
	public String getConfirmMsg()
	{
		try
		{
		    return msgConfirmation.getText();
		}
		catch(Exception e)
		{
			return (e.getMessage());
		}
	}

}
