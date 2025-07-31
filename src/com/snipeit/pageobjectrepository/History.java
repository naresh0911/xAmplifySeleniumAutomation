package com.snipeit.pageobjectrepository;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import com.snipeit.genericlibrary.WebDriverCommonLibrary;

public class History extends WebDriverCommonLibrary{	
	
	@FindBy(xpath = "//tr[2]//a[contains(text(),'Macbook Pro 13')]")
	private WebElement itemInHistoryList;
	
	public String getItemFromHistoryList() {
		waitForXpathPresent("//tr[2]//a[contains(text(),'Macbook Pro 13')]");
		return itemInHistoryList.getText();
	}
}
