package com.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.pages.HomePage;
import com.pages.LandingPage;
import com.pages.LoginPage;
import com.utilities.DataProviders;

public class Tc_001_LoginDDT extends BaseClass {

	@Test(groups = { "DDT" }, dataProvider = "loginDatas", dataProviderClass = DataProviders.class)
	public void loginDDt(String email, String pswd, String exp) {

		try {
			HomePage hp = new HomePage(driver);
			hp.click_sign_login_btn();

			LoginPage lp = new LoginPage(driver);
			lp.enter_email(email);
			lp.enter_password(pswd);
			lp.click_login_btn();

			LandingPage lndpage = new LandingPage(driver);
			boolean targetpage = lndpage.Verify_logged();

			if (exp.equalsIgnoreCase("valid")) {

				if (targetpage) {
					Assert.assertTrue(true);
					lndpage.Click_logout();
				} else {
					Assert.fail("Expected valid login but failed");
				}

			} else if (exp.equalsIgnoreCase("invalid")) {

				if (targetpage) {
					lndpage.Click_logout();
					Assert.fail("Expected invalid login but succeeded");
				} else {
					Assert.assertTrue(true);
				}
			}

		} catch (Exception e) {
			e.printStackTrace();
			Assert.fail("Test failed due to exception: " + e.getMessage());
		}
	}
}