package com.ecommerce.testcases;

import org.testng.annotations.Test;
import org.testng.annotations.Test;

import com.ecommerce.base.BaseClass;
import com.ecommerce.pageobjects.IndexPage;
import com.ecommerce.pageobjects.LoginPage;
import com.ecommerce.pageobjects.MyAccount;

public class TC_MyAccountTest extends BaseClass
{
	
	
	@Test
	
	public void verifySignInfunctionality()
	{
		logger.info("Click on Sign In button");
		IndexPage ipage = new IndexPage(driver);
		ipage.clickOnSignIn();
		
		logger.info("Enter emaild address under email address field");
		MyAccount account = new MyAccount(driver);
		account.enterEmailIdAddress("test9999@gmail.com");
		logger.info("Click on create account button");
		account.clickonCreateAccountButton();
	}

}
