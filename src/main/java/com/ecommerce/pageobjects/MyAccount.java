package com.ecommerce.pageobjects;

import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class MyAccount {

	
	WebDriver driver;
	
	public MyAccount(WebDriver driver)
	{
		PageFactory.initElements(driver , this);
	}
	
	@FindBy(id="email_create")
	WebElement createAccount;
	
	@FindBy(id="SubmitCreate")
	WebElement submitButton;
	
	public void enterEmailIdAddress(String emailAddress)
	{
		createAccount.sendKeys(emailAddress);
	}
	
	public void clickonCreateAccountButton()
	{
		submitButton.click();
	}
}
