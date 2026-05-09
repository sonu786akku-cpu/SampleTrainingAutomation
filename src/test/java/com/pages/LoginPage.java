package com.pages;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class LoginPage extends BasePage {

	public LoginPage(WebDriver driver) {
		super(driver);
	}

	@FindBy(xpath = "//input[@data-qa=\"login-email\"]")
	WebElement login_email_txt;

	@FindBy(xpath = "//input[@placeholder='Password']")
	WebElement password_txt;

	@FindBy(xpath = "//button[@data-qa=\"login-button\"]")
	WebElement login_btn;

	@FindBy(xpath = "//input[@placeholder='Name']")
	WebElement name_txt;

	@FindBy(xpath = "//input[@data-qa='signup-email']")
	WebElement signup_email_txt;

	@FindBy(xpath = "//button[normalize-space()='Signup']")
	WebElement btn_signup;

	public void enter_email(String email) {
		login_email_txt.sendKeys(email);
	}

	public void enter_password(String pswd) {
		password_txt.sendKeys(pswd);
	}

	public void click_login_btn() {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

		WebElement Lgn_btn = wait.until(ExpectedConditions.elementToBeClickable(login_btn));

		Lgn_btn.click();
	}

	public String enter_signup_name(String name) {
		name_txt.sendKeys(name);
		return name;
	}

	public void enter_signup_email(String email) {
		signup_email_txt.sendKeys(email);
	}

	public void click_btn_signup() {
		btn_signup.click();
	}
}

