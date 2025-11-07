package com.ecommerce.pageobjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {

	WebDriver driver;
	// MyActions action = new MyActions();

	public LoginPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(id = "email")
	WebElement email;

	@FindBy(id = "passwd")
	WebElement password;

	@FindBy(id = "SubmitLogin")
	WebElement signInButton;

	@FindBy(xpath = "//a[@title='View my customer account']")
	WebElement userName;

	public void emailId(String Email) {
		email.sendKeys(Email);
	}

	public void password(String Password) {
		password.sendKeys(Password);
	}

	public void signinButton() {
		signInButton.click();

	}

	public String userName() {
		String str = userName.getText();
		return str;
	}

	public String getUrl() {
		return (driver.getCurrentUrl());
	}

}
