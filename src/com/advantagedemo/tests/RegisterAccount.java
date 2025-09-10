package com.advantagedemo.tests;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;
import org.testng.ITestResult;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import com.advantagedemo.genericlibrary.Constants;
import com.advantagedemo.genericlibrary.Driver;
import com.advantagedemo.genericlibrary.WebDriverCommonLibrary;
import com.advantagedemo.pageobjectrepository.Common;
import com.advantagedemo.pageobjectrepository.CreateAccount;
import com.advantagedemo.pageobjectrepository.Login;
import com.advantagedemo.reportslibrary.ReportsLibrary;

public class RegisterAccount {

	// WebDriver declaration
	WebDriver driver;

	// Generic library class declaration
	WebDriverCommonLibrary wCommonLibrary;

	// Object repository classes declaration
	Common commonPage;
	Login loginPage;
	CreateAccount createAccountPage;

	@BeforeClass
	public void configBeforeClass() {

		// WebDriver initialization
		driver = Driver.getDriver();

		// Generic library class initialization
		wCommonLibrary = new WebDriverCommonLibrary();

		// Object repository classes initialization
		commonPage = PageFactory.initElements(Driver.driver, Common.class);
		loginPage = PageFactory.initElements(Driver.driver, Login.class);
		createAccountPage = PageFactory.initElements(Driver.driver, CreateAccount.class);
	}

	@Test(description = "Mandatory field error messages display and clear")
	public void mandatoryFieldErrorMessagesDisplayAndClear() {

		//Open a browser and navigate to : https://www.advantageonlineshopping.com  
		Driver.driver.get(Constants.url);
		wCommonLibrary.waitForPageToLoad();
		wCommonLibrary.maximizeWindow();
		
		//Click the user icon to open the login or register popup
		commonPage.clickMenuUserIcon();
		
		//Click ‘CREATE NEW ACCOUNT’
		loginPage.clickCreateNewAccount();
		
		//Click into and out of the Username, Email, Password and Confirm Password fields
		String blankUsername="";
		String blankEmail="";
		String blankPassword="";
		createAccountPage.enterAccountDetails(blankUsername, blankEmail, blankPassword);
		
		//Verify that errors display and contain the correct content
		String expectedUserNameErrorMessage="Username field is required";
		String expectedEmailErrorMessage="Email field is required";
		String expectedPasswordErrorMessage="Password field is required";
		String expectedConfirmPasswordErrorMessage="Confirm password field is required";
		
		Assert.assertEquals(createAccountPage.getUsernameErrorMessage(), expectedUserNameErrorMessage, "Username Error Message is incorrect");
		Assert.assertEquals(createAccountPage.getEmailErrorMessge(), expectedEmailErrorMessage, "Email Error Message is incorrect");
		Assert.assertEquals(createAccountPage.getPasswordErrorMessge(), expectedPasswordErrorMessage, "Password Error Message is incorrect");
		Assert.assertEquals(createAccountPage.getConfirmPasswordErrorMessge(), expectedConfirmPasswordErrorMessage, "Confirm Password Error Message is incorrect");
				
		//Enter valid data for Username, Email, Password and Confirm Password fields
		createAccountPage.enterAccountDetails(Constants.userName, Constants.email, Constants.password);
		
		//Verify all errors are cleared
		Assert.assertNotEquals(createAccountPage.getUsernameErrorMessage(), expectedUserNameErrorMessage, "Username Error Message is still present");
		Assert.assertNotEquals(createAccountPage.getEmailErrorMessge(), expectedEmailErrorMessage, "Email Error Message is still present");
		Assert.assertNotEquals(createAccountPage.getPasswordErrorMessge(), expectedPasswordErrorMessage, "Password Error Message is still present");
		Assert.assertNotEquals(createAccountPage.getConfirmPasswordErrorMessge(), expectedConfirmPasswordErrorMessage, "Confirm Password Error Message is still present");
		
		//Go back to home page
		commonPage.clickLogoForHomePage();
	}
	
	@AfterMethod
	public void captureScreenshotOnFailure(ITestResult result) {
	    if (ITestResult.FAILURE == result.getStatus()) {
	    	ReportsLibrary rLib = new ReportsLibrary();
	    	rLib.takeScreenshot(result.getName() + "_Failed");
	    }
	}


	@AfterClass
	public void configAfterClass() {
		driver.quit();
	}

}
