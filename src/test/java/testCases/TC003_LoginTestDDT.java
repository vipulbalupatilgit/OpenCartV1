package testCases;

import org.testng.Assert;
//import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import pageObjects.HomePage;
import pageObjects.LoginPage;
import pageObjects.MyAccountPage;
import testBase.BaseClass;
import utilities.DataProviders;

public class TC003_LoginTestDDT extends BaseClass{

	@Test (dataProvider="LoginData", dataProviderClass=DataProviders.class, groups="DatadrivenTest")
	public void verify_loginDDT( String email ,String pwd, String exp) {

		logger.info("Starting TC003_LoginTest" );
		//		HoimePage
		try {


			HomePage hp=new HomePage(driver);
			hp.ClickMyAccount();

			hp.ClickLogin();
			

//					LoginPage
			LoginPage lp=new LoginPage(driver);

			lp.setEmail(email);

			lp.setPassword(pwd);

			lp.ClickLogin();



			//		MyAccountPageVerification
			MyAccountPage macc=new MyAccountPage(driver);

			boolean targetPage=macc.isMyAccountExist();
			if(exp.equalsIgnoreCase("Valid"))
			{
				if(targetPage==true)
				{
					macc.clickLogOut();
					Assert.assertTrue(true);
				}
				else
				{
					Assert.assertTrue(false);
				}
			}

			if(exp.equalsIgnoreCase("Invalid"))
			{
				if(targetPage==true)
				{
					macc.clickLogOut();
					Assert.assertTrue(false);
				}
				else
				{
					Assert.assertTrue(true);
				}
			}
		}
		catch(Exception e)
		{
			//		Assert.fail("An exception occurred: " + e.getMessage());/
			logger.error("Test failed due to exception: " + e.getMessage());
			e.printStackTrace();
			Assert.fail();
		}



		logger.info(" TC003_LoginTest Finished" );

	}




}
