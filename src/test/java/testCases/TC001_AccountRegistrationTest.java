package testCases;

import org.testng.AssertJUnit;
import org.testng.annotations.Test;

import pageObjects.AccountRegistrationPage;
import pageObjects.HomePage;
import testBase.BaseClass;

public class TC001_AccountRegistrationTest extends BaseClass {

	@Test (groups={"Regression","Master"})
	public void Verify_Account_Registration() throws InterruptedException {
		
		

		logger.info("*** Starting TC001_AccountRegistrationTest ***");

		try {

			HomePage hp = new HomePage(driver);

			hp.ClickMyAccount();
			logger.info("Clicked on my account link" );
			
			hp.ClickRegister();
			
			logger.info("Clicked on register link" );

			AccountRegistrationPage regPage = new AccountRegistrationPage(driver);
			
			
			logger.info("Providing customer details" );

			regPage.setFirstName(randomString());
			regPage.setLastName(randomString());
			regPage.setEmail(randomString() + "@gmail.com".toUpperCase());
			regPage.setTelephone(randomNumber());
//			regPage.setPassword(randomString()+"@"+randomNumber());
//			regPage.setPassword(randomAlphaNumberic());
//			Thread.sleep(2000);
	
//			incase of password confirmation
			String password = randomAlphaNumberic();
			regPage.setPassword(password);
			
			regPage.setPasswordConfirmation(password);

			

			regPage.setPrivacyPolicy();
			logger.info("continue confirmation " );
			Thread.sleep(2000);

		
			regPage.clickContinue();
			
			logger.info("Validating confirmation message" );

			String confmsg = regPage.getConfirmationMsg();

			AssertJUnit.assertEquals(confmsg, "Your Account Has Been Created!");

		} catch (Exception e) 
		{
			System.out.println(e.getMessage());
			logger.error("Test fail");
			logger.debug("Debug logs...");
	
			AssertJUnit.fail();
		}
		logger.info("*** Finished TC001_AccountRegistrationTest ***");
//		Thread.sleep(2000);

	}

}
