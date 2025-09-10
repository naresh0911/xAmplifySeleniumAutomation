package com.advantagedemo.pageobjectrepository;

import java.util.List;
import java.util.NoSuchElementException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import com.advantagedemo.genericlibrary.Driver;
import com.advantagedemo.genericlibrary.WebDriverCommonLibrary;

public class CreateAccount extends WebDriverCommonLibrary {

	@FindBy(name = "usernameRegisterPage")
	private WebElement usernameTextField;

	@FindBy(name = "emailRegisterPage")
	private WebElement emailTextField;

	@FindBy(name = "passwordRegisterPage")
	private WebElement passwordTextField;

	@FindBy(name = "confirm_passwordRegisterPage")
	private WebElement confirmPasswordTextField;

	@FindBy(xpath = "//input[@name='usernameRegisterPage']//following-sibling::label")
	private WebElement usernameErrorMessage;

	@FindBy(xpath = "//input[@name='emailRegisterPage']//following-sibling::label")
	private WebElement emailErrorMessage;

	@FindBy(xpath = "//input[@name='passwordRegisterPage']//following-sibling::label")
	private WebElement passwordErrorMessage;

	@FindBy(xpath = "//input[@name='confirm_passwordRegisterPage']//following-sibling::label")
	private WebElement confirmPasswordErrorMessage;

	public void enterAccountDetails(final String username, final String email, final String password) {
		usernameTextField.clear();
		usernameTextField.sendKeys(username);
		emailTextField.clear();
		emailTextField.sendKeys(email);
		passwordTextField.clear();
		passwordTextField.sendKeys(password);
		confirmPasswordTextField.clear();
		confirmPasswordTextField.sendKeys(password);
		sendKeysTab();
	}

	public String getUsernameErrorMessage() {
		return usernameErrorMessage.getText();
	}

	public String getEmailErrorMessge() {
		return emailErrorMessage.getText();
	}

	public String getPasswordErrorMessge() {
		return passwordErrorMessage.getText();
	}

	public String getConfirmPasswordErrorMessge() {
		return confirmPasswordErrorMessage.getText();
	}

}
