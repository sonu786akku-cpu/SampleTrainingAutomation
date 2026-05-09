package com.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.pages.HomePage;
import com.pages.LandingPage;
import com.pages.LoginPage;

public class AutomationYoutube extends BaseClass {

	@Test(groups = { "sanity" })
	public void AutomationYtbe() {
		try {
			logger.info("*****Started the execution********");
		HomePage hp = new HomePage(driver);

		hp.click_sign_login_btn();
			logger.info("***** Clicked on Sign/Login button ****");
		LoginPage lp = new LoginPage(driver);
			logger.info("******* Landed on Login Page ******");
		lp.enter_email(p.getProperty("email"));
		logger.info("***** Entered the email ******");
		lp.enter_password(p.getProperty("password"));
		logger.info("****** Entered the password ******");

		lp.click_login_btn();
		LandingPage lndpage = new LandingPage(driver);

		logger.info(" ***** Clicked on Login button ******");


		boolean expected = lndpage.Verify_logged();
		logger.info(" ****** After the Login ******");
		if (expected == true) {
			Assert.assertTrue(true);
		} else {
			Assert.assertFalse(false);
			logger.error("Test failed");
			logger.debug("debug logs");
			Assert.assertTrue(false);
		}
	} catch (Exception e) {
		logger.error("test failed");
		logger.debug("debug");
		Assert.fail();

	}
	}

}
