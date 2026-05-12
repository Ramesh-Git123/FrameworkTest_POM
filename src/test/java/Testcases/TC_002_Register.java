package Testcases;

import org.testng.annotations.Test;

import PageObjects.Page_001_HomePage;
import PageObjects.Page_002_Register;
import TestBase.BaseClass;

public class TC_002_Register extends BaseClass {
	
	//1.For entering manual data (Without random data)
	//@Test
	public void verifyRegisterManual() throws InterruptedException
	{
		Page_001_HomePage hp= new Page_001_HomePage(driver); //Pre-require:My account (call from which is already define in other class)
		hp.clickOnMyAccount();  //Pre-require:My Account
		hp.clickOnRegister();  //Pre-require:Register
		
		Page_002_Register reg= new Page_002_Register(driver);
		reg.clickFirstName("testFirst"); //Firstname
		reg.clickLastName("testLast"); //Lastname
		reg.clickEmail("test54y@gmail.com");
		reg.clickTelephone("9876543210");
		reg.clickPassword("test@123");
		reg.clickConfimPassword("test@123");
		reg.clickCheckbox();
		reg.clickContinueBtn();
		System.out.println(reg.getConfirmMsg());
		
	}
	
	//2.For random data
	@Test (groups= {"Sanity","Master"})
	public void verifyRegisterRandomData() throws InterruptedException
	{
		Page_001_HomePage hprandom= new Page_001_HomePage(driver); 
		hprandom.clickOnMyAccount();  
		hprandom.clickOnRegister();  
		
		Page_002_Register regrandom= new Page_002_Register(driver);
		regrandom.clickFirstName(randomString().toUpperCase()); 
		regrandom.clickLastName(randomString()); 
		regrandom.clickEmail(randomAlphanumeric()+"@gmail.com");
		regrandom.clickTelephone(randomNumber());
		
		String password=randomAlphanumeric();  //for password and confirm password will same
		regrandom.clickPassword(password);
		regrandom.clickConfimPassword(password);
		regrandom.clickCheckbox();
		regrandom.clickContinueBtn();
		System.out.println(regrandom.getConfirmMsg());
	}

}
