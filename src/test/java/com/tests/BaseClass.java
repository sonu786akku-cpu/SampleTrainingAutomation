package com.tests;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.net.URL;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.Properties;

import org.apache.commons.io.FileUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.Platform;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;

public class BaseClass {

	public static WebDriver driver;
	public Properties p;
	public Logger logger;

	@SuppressWarnings({ "deprecation" })
	@Parameters({ "os", "browser" })
	@BeforeClass(groups = { "sanity", "SignupLogin", "regression", "DDT" }, alwaysRun = true)

	public void setUp(String os, String br) throws IOException {

		try {
			// Load config.properties
			FileInputStream file = new FileInputStream(".//src//test//resources//config.properties");

			p = new Properties();
			p.load(file);
			System.out.println("Execution Env = " + p.getProperty("execution_env"));

			// ---------- Chrome Options ----------
			ChromeOptions options = new ChromeOptions();

			Map<String, Object> prefs = new HashMap<>();

			// Disable password save popup
			prefs.put("credentials_enable_service", false);
			prefs.put("profile.password_manager_enabled", false);

			// Disable autofill popups
			prefs.put("autofill.profile_enabled", false);
			prefs.put("autofill.credit_card_enabled", false);

			// Disable browser permissions popups
			prefs.put("profile.default_content_setting_values.notifications", 2);
			prefs.put("profile.default_content_setting_values.geolocation", 2);
			prefs.put("profile.default_content_setting_values.media_stream_mic", 2);
			prefs.put("profile.default_content_setting_values.media_stream_camera", 2);

			options.setExperimentalOption("prefs", prefs);

			// Remove automation banner
			options.setExperimentalOption("excludeSwitches", Arrays.asList("enable-automation"));

			options.setExperimentalOption("useAutomationExtension", false);

			// Browser arguments
			options.addArguments("--start-maximized");
			options.addArguments("--disable-popup-blocking");
			options.addArguments("--disable-notifications");
			options.addArguments("--disable-save-password-bubble");
			options.addArguments("--disable-infobars");
			options.addArguments("--remote-allow-origins=*");

			// Headless from config.properties
			String headless = p.getProperty("headless", "false");

			if (headless.equalsIgnoreCase("true")) {
				options.addArguments("--headless=new");
			}

			logger = LogManager.getLogger(this.getClass());


			if (p.getProperty("execution_env").equalsIgnoreCase("remote")) {
				DesiredCapabilities cap = new DesiredCapabilities();
				if (os.equalsIgnoreCase("windows")) {
					cap.setPlatform(Platform.WINDOWS);
				} else if (os.equalsIgnoreCase("Linux")) {
					cap.setPlatform(Platform.LINUX);

				} else if (os.equalsIgnoreCase("Mac")) {
					cap.setPlatform(Platform.MAC);
				} else {
					System.out.println("Invalid Platform");
					return;
				}

				switch (br.toLowerCase()) {
				case "chrome":
					cap.setBrowserName("chrome");
					break;
				case "firefox":
					cap.setBrowserName("firefox");
					break;
				case "edge":
					cap.setBrowserName("edge");
					break;
				default:
					System.out.println("Invalid browser");
					return;

				}
				driver = new RemoteWebDriver(new URL("http://localhost:4444/wd/hub"), cap);
			}


			if (p.getProperty("execution_env").equalsIgnoreCase("local")) {
				switch (br.toLowerCase()) {
				case "chrome":
					driver = new ChromeDriver(options);
					break;
				case "firefox":
					driver = new FirefoxDriver();
					break;
				default:
					throw new RuntimeException("Invalid browser : " + br);
				}
			}


			// Waits
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
			driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(30));

			// Open URL
			driver.get(p.getProperty("Url"));
			// driver.get("https://automationexercise.com/");

			logger.info("Browser launched successfully");

			// Remove website ads/popups
			removeWebsitePopups();

		} catch (Exception e) {
			e.printStackTrace();
			throw new RuntimeException("Setup failed : " + e.getMessage());
		}
	}

	// ---------- Remove DOM Popups ----------
	public void removeWebsitePopups() {

		try {

			JavascriptExecutor js = (JavascriptExecutor) driver;

			js.executeScript(
					"document.querySelectorAll('iframe,.modal,.popup,.overlay,.ads')" + ".forEach(e => e.remove());");

			logger.info("Website popups removed");

		} catch (Exception e) {
			logger.info("No popup found");
		}
	}

	public void closePopupIfPresent() {

		try {

			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));

			// Close button on popup
			WebElement closeBtn = wait.until(ExpectedConditions.elementToBeClickable(
					By.xpath("//*[text()='Close' or text()='close' or text()='✖' or text()='×']")));

			closeBtn.click();

			System.out.println("Popup closed");

		} catch (Exception e) {

			System.out.println("No popup present");
		}
	}

	// ---------- Random Name ----------
	@SuppressWarnings("deprecation")
	public String RandomAlpha() {
		return org.apache.commons.lang3.RandomStringUtils.randomAlphabetic(6);
	}

	// ---------- Random Number ----------
	@SuppressWarnings("deprecation")
	public String randomNumber() {
		return org.apache.commons.lang3.RandomStringUtils.randomNumeric(10);
	}

	// ---------- Random AlphaNumeric ----------
	@SuppressWarnings("deprecation")
	public String randomAlphaNumeric() {
		String alpha = org.apache.commons.lang3.RandomStringUtils.randomAlphabetic(3);

		String num = org.apache.commons.lang3.RandomStringUtils.randomNumeric(3);

		return alpha + num;
	}

	@AfterClass(groups = { "sanity", "SignupLogin", "regression", "DDT" }, alwaysRun = true)
	public void tearDown() {

		try {

			if (driver != null) {
				driver.quit();
				logger.info("Browser closed successfully");
			}

		} catch (Exception e) {
			logger.error("Browser close failed");
		}
	}




	public String captureScreenShot(String tname) throws IOException {
		if (driver == null) {
			throw new RuntimeException("Driver is null");
		}
		String timeStamp = new SimpleDateFormat("yyyy.MM.dd.HH.mm.ss").format(new Date());
		TakesScreenshot takesScreenshot = (TakesScreenshot) driver;
		File sourceFile = takesScreenshot.getScreenshotAs(OutputType.FILE);
		String targetPath = System.getProperty("user.dir") + "\\Screenshot\\" + tname + "_" + timeStamp + ".png";
		File targetFile = new File(targetPath);
		FileUtils.copyFile(sourceFile, targetFile);
		return targetPath;

	}


}
