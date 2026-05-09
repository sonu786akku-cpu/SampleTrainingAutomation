package com.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class LandingPage extends BasePage {
	public LandingPage(WebDriver driver) {
		super(driver);

	}

	@FindBy(xpath = "//li[10]//a[1]")
	WebElement Logged;

	@FindBy(xpath = "//a[normalize-space()='Logout']")
	WebElement logout;

	public boolean Verify_logged() {
		return Logged.isDisplayed();
	}

	public void Click_logout() {
		logout.click();
	}

}
