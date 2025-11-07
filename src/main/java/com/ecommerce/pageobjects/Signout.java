package com.ecommerce.pageobjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Signout {

	
	WebDriver driver;
	// MyActions action = new MyActions();

	public Signout(WebDriver driver) {
		
		PageFactory.initElements(driver, this);
	}

	@FindBy(xpath = "//a[@title='Log me out']")
	WebElement signoutButton;
	
	public void SignoutButton()
	{
		signoutButton.click();
	}
}
