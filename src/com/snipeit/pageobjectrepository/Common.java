package com.snipeit.pageobjectrepository;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import com.snipeit.genericlibrary.WebDriverCommonLibrary;

public class Common extends WebDriverCommonLibrary{
	
	@FindBy(xpath = "//a[normalize-space(text())='Create New']")
	private WebElement createNew;
	
	@FindBy(xpath = "//a[@href='https://demo.snipeitapp.com/hardware/create']")
	private WebElement assetOption;
	
	@FindBy(id="tagSearch")
	private WebElement lookupAssetTagTextfield;
	
	@FindBy(id="topSearchButton")
	private WebElement topSearchButton;
	
	public void createNewClick() {
		createNew.click();
	}
	
	public void assetClick() {
		assetOption.click();
		waitForPageToLoad();
	}
	
	public void lookupAssetTag(final String assetTag) {
		assetOption.clear();
		assetOption.sendKeys(assetTag);
		topSearchButton.click();
		waitForPageToLoad();
	}
}
