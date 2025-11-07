package com.ecommerce.testcases;

import java.io.IOException;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.ecommerce.base.BaseClass;
import com.ecommerce.dataprovider.LoginData;
import com.ecommerce.pageobjects.IndexPage;
import com.ecommerce.pageobjects.LoginPage;
import com.ecommerce.pageobjects.Signout;
import com.ecommerce.utilites.ReadExcelFile;

public class TC_MyAccountDataDrivenTest extends BaseClass{

	LoginPage lp;
	IndexPage ipage;
	Signout signout;
	
	@Test(dataProvider = "LoginDataProvider" , dataProviderClass = LoginData.class)
	public void verifyLoginDataDriven(String email, String password, String expectedusername) throws IOException {
		
		ipage = new IndexPage(driver);
		ipage.clickOnSignIn();
		
		
		lp = new LoginPage(driver);
		lp.emailId(email);
		lp.password(password);
		lp.signinButton();
		
		//logger.info(lp.getUrl());
		
		signout= new Signout(driver);
		String actualusername = lp.userName();
		if(actualusername.equals(expectedusername))
		{
			Assert.assertTrue(true);
			signout.SignoutButton();
		}
		else
		{
			captureScreenShot(driver, "Signout");
			Assert.assertTrue(false);
		}
		
		
	}
	
	

	
}
