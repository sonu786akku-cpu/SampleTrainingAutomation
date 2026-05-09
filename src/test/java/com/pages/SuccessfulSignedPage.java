package com.pages;

import java.time.Duration;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class SuccessfulSignedPage extends BasePage {

	public SuccessfulSignedPage(WebDriver driver) {
		super(driver);
		// TODO Auto-generated constructor stub
	}

	@FindBy(xpath = "//b[normalize-space()='Account Created!']")
	WebElement AccCreated_Msg;
	@FindBy(xpath = "//a[normalize-space()='Continue']")
	WebElement btn_continue;

	public String verify_Signed() {
		return AccCreated_Msg.getText();
}

	public void Click_continue() {
		safeClick(btn_continue);
	}

	public void safeClick(WebElement element) {

		try {

			verify_Signed();

			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

			wait.until(ExpectedConditions.elementToBeClickable(element));

			JavascriptExecutor js = (JavascriptExecutor) driver;

			js.executeScript("arguments[0].scrollIntoView(true);", element);

			js.executeScript("arguments[0].click();", element);

		} catch (Exception e) {

			throw new RuntimeException("Unable to click element : " + e.getMessage());
		}
	}
}