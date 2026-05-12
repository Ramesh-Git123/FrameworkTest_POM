package Testcases;

import org.testng.annotations.Test;

import PageObjects.HomePage;
import PageObjects.Page_001_HomePage;
import TestBase.BaseClass;

public class TC_001_HomePage extends BaseClass {
	
	@Test(groups = { "Sanity" })
	public void verifyMyAccount()
	{
		Page_001_HomePage hp= new Page_001_HomePage(driver);
		hp.clickOnMyAccount();	
		hp.clickOnRegister();
		System.out.println("Registration is successfully");
	}
	

}
