package com.snipeit.pageobjectrepository;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import com.snipeit.genericlibrary.Constants;
import com.snipeit.genericlibrary.WebDriverCommonLibrary;

public class Login extends WebDriverCommonLibrary {
	
	@FindBy(id="username")
	private WebElement userTextfield;
	
	@FindBy(id="password")
	private WebElement passwordTextfield;
	
	@FindBy(id="submit")
	private WebElement loginButton;
	
	public void login() {
		userTextfield.clear();
		userTextfield.sendKeys(Constants.user);
		passwordTextfield.clear();
		passwordTextfield.sendKeys(Constants.pwd);
		loginButton.click();
		waitForPageToLoad();
	}

}
