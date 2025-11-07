package com.ecommerce.base;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

import org.apache.commons.io.FileUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.ie.InternetExplorerDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

import com.ecommerce.utilites.ReadConfig;

public class BaseClass {

	ReadConfig readConfig;

	protected String emailAddress;
	protected String password;
	
	
	public static WebDriver driver;
	public static Logger logger;
	public static ChromeOptions options;

	@BeforeClass
	public void appLanch() {
		readConfig = new ReadConfig();
		String url = readConfig.getBaseUrl();
		String browser = readConfig.getBrowser();

		emailAddress = readConfig.getEmail() ;
		password = readConfig.getPassword();
		
		if (browser.equalsIgnoreCase("Chrome")) {
			options = new ChromeOptions();
			Map<String, Object> prefs = new HashMap<>();
			prefs.put("credentials_enable_service", false);
			prefs.put("profile.password_manager_enabled", false);
			prefs.put("profile.password_manager_leak_detection", false);
			options.setExperimentalOption("prefs", prefs);

			driver = new ChromeDriver(options);
		
		} else if (browser.equalsIgnoreCase("Firefox")) {
			driver = new FirefoxDriver();
		} else if (browser.equalsIgnoreCase("IE")) {
			driver = new InternetExplorerDriver();
		}

		logger = LogManager.getLogger(BaseClass.class);
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get(url);
		
		
	}


	public void captureScreenShot(WebDriver driver, String testName) throws IOException {
		// step1: convert webdriver object to TakesScreenshot interface
		TakesScreenshot screenshot = ((TakesScreenshot) driver);

		// step2: call getScreenshotAs method to create image file

		File src = screenshot.getScreenshotAs(OutputType.FILE);

		File dest = new File(System.getProperty("user.dir") + "/ScreenShot/" + testName + ".png");

		// step3: copy image file to destination
		FileUtils.copyFile(src, dest);
	}

	

	
	@AfterClass
	public void closeBrowser() {
		if (driver != null) {
			driver.quit();
		}

	}
	
	
}
