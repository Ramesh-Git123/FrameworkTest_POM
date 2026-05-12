package Testcases;

import org.testng.Assert;
import org.testng.annotations.Test;

import PageObjects.Page_001_HomePage;
import PageObjects.Page_003_Login;
import TestBase.BaseClass;
import Utilities.DataProvidersDemo;

public class TC_004_Login_DDT extends BaseClass{
	/*
	Login page DDT:(Pre-requisition)
	   1.Create CLASS (DataProvidersDemo) in Utility package for exel data
	   2.Create CLASS (ExcelUtilities) in Utility package for excel data
	   3.Create excel file (TestData>testdata.xlsx) in Utility package for excel data
	 */
	
	@Test(dataProvider="LoginData", dataProviderClass = DataProvidersDemo.class, groups= {"Sanity","DataDriver","Master"})
	public void verifyLogin_DDT(String email,String pwd,String exp) throws InterruptedException
	{
		try
		{
		Page_001_HomePage hp= new Page_001_HomePage(driver);
		hp.clickOnMyAccount();
		hp.clickOnLogin();
		
		Page_003_Login lp= new Page_003_Login(driver);
		lp.setEmail(email);
		lp.setPassword(pwd);
		lp.clickLoginBtn();
		
		//Take "Response" from excel file
		if(exp.equalsIgnoreCase("Valid"))
		{
			lp.clickLogout();
			Assert.assertTrue(true);  // data is correct and login successfully
		}
		else
		{
			Assert.assertTrue(false);  // data is incorect and login is failed
		}
		
		if(exp.equalsIgnoreCase("Invalid"))
		{
			lp.clickLogout();
			Assert.assertTrue(false);  
		}
		else
		{
			Assert.assertTrue(true);
		}
	
	}

		catch(Exception e)
		{
			Assert.fail();
			//Thread.sleep(3000);
		}
		Thread.sleep(3000);
	}
}
	


