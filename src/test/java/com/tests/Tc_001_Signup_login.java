package com.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.pages.HomePage;
import com.pages.LandingPage;
import com.pages.LoginPage;
import com.pages.SignupDetails;
import com.pages.SuccessfulSignedPage;

public class Tc_001_Signup_login extends BaseClass {

	@Test(groups = { "SignupLogin" })
	public void verify_Signup_login() {
		try {
			HomePage hp = new HomePage(driver);
			hp.click_sign_login_btn();
			LoginPage lp = new LoginPage(driver);
			lp.enter_signup_name(RandomAlpha());
			lp.enter_signup_email(randomAlphaNumeric() + "@gmail.com");
			lp.click_btn_signup();
			SignupDetails signupPage = new SignupDetails(driver);
			signupPage.selectGender("Mr");
			/*
			 * signupPage.enterName(RandomAlpha());
			 * signupPage.enterEmail(randomAlphaNumeric() + "@gmail.com");
			 */
			signupPage.enterPswd(randomAlphaNumeric());
			signupPage.DateOfBirth("30", "January", "1998");
			signupPage.newsletter_checkbox();
			signupPage.received_checkbox();
			signupPage.Enter_firstName(RandomAlpha());
			signupPage.Enter_LastName(RandomAlpha());
			signupPage.Enter_Address(randomAlphaNumeric());
			signupPage.selectCountry("India");
			signupPage.Enter_State(RandomAlpha());
			signupPage.Enter_city(RandomAlpha());
			signupPage.Enter_Zipcode(randomNumber());
			signupPage.Enter_MobileNo(randomNumber());
			signupPage.Click_Signup();
			SuccessfulSignedPage successSigned = new SuccessfulSignedPage(driver);
			String expected = successSigned.verify_Signed();
			Assert.assertEquals(expected, "ACCOUNT CREATED!");
			successSigned.Click_continue();
			// safeClick(successSigned.Click_continue);
			LandingPage lndpage = new LandingPage(driver);
			closePopupIfPresent();
			boolean exp = lndpage.Verify_logged();
			Assert.assertEquals(exp, true);
		} catch (Exception e) {
			e.printStackTrace();
			Assert.fail(e.getMessage());
		}

	}

}
