package com.ecommerce.pageobjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class AccountCreationPage {

	WebDriver driver;

	public AccountCreationPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}

	@FindBy(xpath = "//input[@id='id_gender2']")
	WebElement salutation;

	@FindBy(id = "customer_firstname")
	WebElement firstname;

	@FindBy(id = "customer_lastname")
	WebElement lastname;

	@FindBy(id = "passwd")
	WebElement password;

	@FindBy(xpath = "(//span[text()='Register'])")
	WebElement registerButton;

	@FindBy(xpath = "(//div[@id='center_column']//p[1])")
	WebElement acccountcreated;
	
	public void salutation() {
		salutation.click();
	}

	public void firstName(String fname) {
		firstname.sendKeys(fname);
	}

	public void lastName(String lname) {
		lastname.sendKeys(lname);
	}

	public void passWord(String pwd) {
		password.sendKeys(pwd);
	}

	public void registerButton() {
		registerButton.click();
	}

	public String getAccountCreationMessage() {
		
		String str = acccountcreated.getText();
		return str;
	}

	
	
}
