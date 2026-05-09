package com.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class HomePage extends BasePage {

	public HomePage(WebDriver driver) {
		super(driver);
	}

	@FindBy(xpath = "//a[normalize-space()='Signup / Login']")
	WebElement sign_login_btn;

	public void click_sign_login_btn() {
		sign_login_btn.click();
	}
}
