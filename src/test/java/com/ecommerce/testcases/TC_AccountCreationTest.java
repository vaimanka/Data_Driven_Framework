package com.ecommerce.testcases;

import org.testng.annotations.Test;
import org.testng.AssertJUnit;
import org.testng.Assert;
import org.testng.annotations.Test;

import com.ecommerce.base.BaseClass;
import com.ecommerce.pageobjects.AccountCreationPage;
import com.ecommerce.pageobjects.IndexPage;
import com.ecommerce.pageobjects.LoginPage;
import com.ecommerce.pageobjects.MyAccount;

public class TC_AccountCreationTest extends BaseClass {

	IndexPage ipage;
	MyAccount account;
	AccountCreationPage accountcreation;
	LoginPage lp;

	@Test(enabled = false)
	public void accountcreationpage() throws InterruptedException {
		logger.info("Click on Sign In button");
		ipage = new IndexPage(driver);
		ipage.clickOnSignIn();

		logger.info("Enter emaild address under email address field");
		account = new MyAccount(driver);
		account.enterEmailIdAddress("test290@gmail.com");
		logger.info("Click on create account button");
		account.clickonCreateAccountButton();

		Thread.sleep(2000);
		accountcreation = new AccountCreationPage(driver);
		logger.info("Select salutation");
		accountcreation.salutation();
		logger.info("Enter firstname");
		accountcreation.firstName("abc");
		logger.info("Enter lastname");
		accountcreation.lastName("xyz");
		logger.info("Enter password");
		accountcreation.passWord("test@345");
		logger.info("Click on register button");
		accountcreation.registerButton();

		logger.info("validate account has created or not");
		String text = accountcreation.getAccountCreationMessage();
		Assert.assertEquals(text, "Your account has been created.");

	}

	@Test
	public void verifyLoginPage() throws Throwable {

		ipage = new IndexPage(driver);
		ipage.clickOnSignIn();

		lp = new LoginPage(driver);
		lp.emailId(emailAddress);
		lp.password(password);
		lp.signinButton();

		logger.info(lp.getUrl());

		String actualusername = lp.userName();
		if (actualusername.equals("Vaibhav mankar")) {
			Assert.assertTrue(true);
		} else {
			captureScreenShot(driver, "LoginPage");
			Assert.assertTrue(false);
		}
	}
}
