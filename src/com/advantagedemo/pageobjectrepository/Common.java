package com.advantagedemo.pageobjectrepository;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import com.advantagedemo.genericlibrary.WebDriverCommonLibrary;

public class Common extends WebDriverCommonLibrary{
	
	@FindBy(id="menuUser")
	private WebElement menuUserIcon;
	
	@FindBy(id="topSearchButton")
	private WebElement topSearchButton;
	
	@FindBy(xpath="//span[text()='dvantage']")
	private WebElement logo;
	
	public void clickMenuUserIcon() {
		menuUserIcon.click();
		waitForPageToLoad();
	}
	
	public void clickLogoForHomePage() {
		logo.click();
	}
}
