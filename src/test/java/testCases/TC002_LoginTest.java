package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.HomePage;
import pageObjects.LoginPage;
import pageObjects.MyAccountPage;
import testBase.BaseClass;

public class TC002_LoginTest extends BaseClass{

	@Test (groups={"Sanity","Master"})
	public void verify_login() {
		
		logger.info("Starting TO002_LoginTest" );
//		HomePage
		try {
			
		
		HomePage hp=new HomePage(driver);
		
		hp.ClickMyAccount();
		hp.ClickLogin();
		logger.info("on login page" );

//		LoginPage
		LoginPage lp=new LoginPage(driver);
		
		lp.setEmail(p.getProperty("email"));
		lp.setPassword(p.getProperty("password"));
		lp.ClickLogin();
		logger.info("Successfully logged in" );

		
//		MyAccountPageVerification
		MyAccountPage MyAcc=new MyAccountPage(driver);
		
		boolean targetpage=MyAcc.isMyAccountExist();
		Assert.assertTrue(targetpage);
		MyAcc.clickLogOut();
		}
		catch (Exception e)
		{
			Assert.fail();
		}
		
		
		logger.info(" TO002_LoginTest Finished" );
		
	}
	
	
	
	
}
