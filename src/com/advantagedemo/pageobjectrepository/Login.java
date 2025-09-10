package com.advantagedemo.pageobjectrepository;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import com.advantagedemo.genericlibrary.WebDriverCommonLibrary;

public class Login extends WebDriverCommonLibrary {
	
	final String createNewAccountXpath="//a[text()='CREATE NEW ACCOUNT']";
	
	@FindBy(xpath = createNewAccountXpath)
	private WebElement createNewAccount;
	
	@FindBy(name="username")
	private WebElement usernameTextfield;
	
	@FindBy(name="password")
	private WebElement passwordTextfield;
	
	@FindBy(id="sign_in_btn")
	private WebElement signInButton;
	
	public void clickCreateNewAccount() {
		waitForXpathPresent(createNewAccountXpath);
		createNewAccount.click();
		waitForPageToLoad();
	}
	
	public void signIn(final String user, final String pwd) {
		usernameTextfield.clear();
		usernameTextfield.sendKeys(user);
		passwordTextfield.clear();
		passwordTextfield.sendKeys(pwd);
		signInButton.click();
		waitForPageToLoad();
	}
	
	

}
