package com.pages;

import java.time.Duration;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class SignupDetails extends BasePage {

	public SignupDetails(WebDriver driver) {
		super(driver);
	}

	@FindBy(xpath = "//input[@id='id_gender1']")
	WebElement radio_btn_Mr;
	@FindBy(xpath = "//input[@id='id_gender2']")
	WebElement radio_btn_Mrs;
	@FindBy(xpath = "//input[@id='name']")
	WebElement txt_fullName;

	@FindBy(xpath = "//input[@id='email']")
	WebElement email_id;

	@FindBy(xpath = "//input[@id='password']")
	WebElement txt_pswd;
	@FindBy(xpath = "//select[@id='months']")
	WebElement months_drpdwn;

	@FindBy(xpath = "//select[@id='days']")
	WebElement days_drpdwn;
	@FindBy(xpath = "//select[@id='years']")
	WebElement years_drpdwn;

	@FindBy(xpath = "//input[@id='optin']")
	WebElement recieved_checkbox;

	@FindBy(xpath = "//input[@id='newsletter']")
	WebElement newsletter_checkbox;
	@FindBy(xpath = "//input[@id='first_name']")
	WebElement txt_firstName;

	@FindBy(xpath = "//input[@id='last_name']")
	WebElement txt_lastName;

	@FindBy(xpath = "//input[@id='address1']")
	WebElement txt_address;

	@FindBy(xpath = "//select[@id='country']")
	WebElement country_drpdwn;
	@FindBy(xpath = "//input[@id='state']")
	WebElement txt_state;
	@FindBy(xpath = "//input[@id='city']")
	WebElement txt_city;

	@FindBy(xpath = "//input[@id='zipcode']")
	WebElement txt_zipcode;

	@FindBy(xpath = "//input[@id='mobile_number']")
	WebElement txt_mobileNo;
	@FindBy(xpath = "//button[normalize-space()='Create Account']")
	WebElement btn_createAcc;

	public void selectCountry(String countryName) {
		Select dropdown = new Select(country_drpdwn);
		dropdown.selectByContainsVisibleText(countryName);
	}

	public void selectGender(String gender) {

		if (gender.equalsIgnoreCase("Mr")) {
			radio_btn_Mr.click();
		} else if (gender.equalsIgnoreCase("Mrs")) {
			radio_btn_Mrs.click();
		}

	}

	public void enterName(String fname) {
		txt_fullName.sendKeys(fname);
	}

	public void enterEmail(String email) {

		scrollToElement(email_id);
		email_id.sendKeys(email);
		/*
		 * WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		 * 
		 * 
		 * WebElement emails = wait.until(ExpectedConditions.visibilityOf(email_id));
		 * 
		 * JavascriptExecutor js = (JavascriptExecutor) driver;
		 * js.executeScript("arguments[0].scrollIntoView({block:'center'});", emails);
		 * wait.until(ExpectedConditions.elementToBeClickable(emails));
		 * 
		 * 
		 * emails.clear();
		 * 
		 * emails.sendKeys(email);
		 */
	}

	public void enterPswd(String paswd) {
		txt_pswd.sendKeys(paswd);
	}

	public void DateOfBirth(String days, String month, String year) {
		Select day = new Select(days_drpdwn);
		day.selectByContainsVisibleText(days);
		Select mon = new Select(months_drpdwn);
		mon.selectByContainsVisibleText(month);

		Select years = new Select(years_drpdwn);
		years.selectByContainsVisibleText(year);
	}

	public void received_checkbox() {
		recieved_checkbox.click();
	}

	public void newsletter_checkbox() {
		newsletter_checkbox.click();

	}

	public void Enter_firstName(String fname) {
		txt_firstName.sendKeys(fname);
	}

	public void Enter_LastName(String lname) {
		txt_lastName.sendKeys(lname);
	}

	public void Enter_Address(String address) {
		txt_address.sendKeys(address);
	}

	public void Enter_State(String state) {
		txt_state.sendKeys(state);
	}

	public void Enter_city(String city) {
		txt_city.sendKeys(city);
	}

	public void Enter_Zipcode(String zipcode) {
		txt_zipcode.sendKeys(zipcode);
	}

	public void Enter_MobileNo(String mobileno) {
		txt_mobileNo.sendKeys(mobileno);
	}

	/*
	 * public void Click_Signup() { btn_createAcc.click(); }
	 */
	public void Click_Signup() {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

		wait.until(ExpectedConditions.visibilityOf(btn_createAcc));

		JavascriptExecutor js = (JavascriptExecutor) driver;

		js.executeScript("arguments[0].scrollIntoView(true);", btn_createAcc);

		js.executeScript(
				"document.querySelectorAll(\"iframe[id*='google'], iframe[src*='ads'], iframe[title*='Advertisement']\")"
						+ ".forEach(el => el.remove());");

		wait.until(ExpectedConditions.elementToBeClickable(btn_createAcc));

		js.executeScript("arguments[0].click();", btn_createAcc);
	}

}
