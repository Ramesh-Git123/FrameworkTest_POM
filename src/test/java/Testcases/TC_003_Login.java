package Testcases;

import org.testng.Assert;
import org.testng.annotations.Test;

import PageObjects.Page_001_HomePage;
import PageObjects.Page_003_Login;
import TestBase.BaseClass;

public class TC_003_Login extends BaseClass{
	
	@Test (groups= {"Sanity","Regression","Master"})
	public void verifyLoginPage() throws InterruptedException
	{
		//pre require:
		Page_001_HomePage hp= new Page_001_HomePage(driver);
		hp.clickOnMyAccount();	//my account
		hp.clickOnLogin();      //login link
		
		Page_003_Login lp= new Page_003_Login(driver);
		lp.setEmail(prop.getProperty("email"));        //call from property file
		lp.setPassword(prop.getProperty("password"));
		lp.clickLoginBtn();
		
		//My Account
		try
		{
		boolean targetpage=lp.myAccountExist();
		Assert.assertTrue(targetpage);
		System.out.println("My account is exist");
		}
		catch(Exception e)
		{
			Assert.fail();
			System.out.println("My account is not exist");
		}
		
		//Thread.sleep(3000);
		lp.clickLogout();
		System.out.println("Website - logout is successfully");
		
		//full screenshot (login page)
		fullScreenshot();
		
		//specific screenshot (menu page) first take xpath of specif location in "Base class"
		specificScreenshot();
		
		
	}

}
