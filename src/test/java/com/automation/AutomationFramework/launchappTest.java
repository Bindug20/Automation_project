package com.automation.AutomationFramework;

import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import Utilities.ExcelUtils;
import base.BaseTest;
import pageObjects.LoginPage;

import org.testng.AssertJUnit;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;

public class launchappTest extends BaseTest{

	LoginPage page;
	 
	@BeforeClass
	public void pageSetUp() {
		page = new LoginPage(driver);
	}
	
	
	@Test (priority=0,enabled=true)
	public void launchappandvalidatetitle() {
		
		String actualpagetitle =driver.getTitle(); // return swag labs
		String expectedpagetitle= "Swag Labs";
		AssertJUnit.assertEquals(actualpagetitle, expectedpagetitle);
		AssertJUnit.assertTrue(page.isUsernameDisplayed());
		AssertJUnit.assertTrue(page.isPasswordDisplayed());
		AssertJUnit.assertTrue(page.isLoginBtnEnabled());
	}
	
	@Test(priority=1,enabled=true)
	public void invalidLoginTest() {
	
	String username =
            ExcelUtils.getTestData("InvalidLogin", "Username");

    String password =
            ExcelUtils.getTestData("InvalidLogin", "Password");

    String expectedError =
            ExcelUtils.getTestData("InvalidLogin", "ExpectedResult");
    
    page.loginToAppliation(username, password);
	
	String error = driver.findElement(By.cssSelector("h3")).getText();
	AssertJUnit.assertTrue(expectedError.contains("Username and password do not match"));
	}
	
	@Test(priority=2,enabled=true)
	public void emptyCredentialsTest() {
		driver.navigate().refresh();
	    page.clickLogin();
	    String error = page.getErrorMsg();
	    AssertJUnit.assertTrue(error.contains("Username is required"));
	}
	
	@Test(priority=3,enabled=true)
	public void lockedUserTest() {
	driver.navigate().refresh();	
	page.loginToAppliation("locked_out_user", "secret_sauce");
	
	String error = page.getErrorMsg();
	Assert.assertTrue(error.contains("locked out"));
	}
	
	@Test (priority=4,enabled=true)
	public void logintoapp() {
		driver.navigate().refresh();
		page.loginToAppliation("standard_user", "secret_sauce");
		
		// after login
		String currentUrl = driver.getCurrentUrl();
		Assert.assertTrue(currentUrl.contains("inventory"));
	}
	
	@Test(priority=5 ,enabled=true)
	public void logoutTest() {
	    page.logoutApplication();
	    Assert.assertTrue(driver.getCurrentUrl().contains("saucedemo"));
	}
	
	
}