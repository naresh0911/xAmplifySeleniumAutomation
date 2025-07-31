package com.snipeit.pageobjectrepository;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class Asset {

	@FindBy(css = "span.js-copy-assettag")
	private WebElement assetTag;
	
	@FindBy(xpath="//div[strong[text()='Status']]/following-sibling::div")
	private WebElement status;
	
	@FindBy(xpath="//div[strong[text()='Status']]/following-sibling::div/a")
	private WebElement checkoutUser;
	
	@FindBy(xpath="//div[strong[contains(text(),'Category')]]/following-sibling::div/a")
	private WebElement category;
	
	@FindBy(xpath="//div[strong[contains(text(),'Model')]]/following-sibling::div/a")
	private WebElement model;
	
	public String getAssetTag() {
		return assetTag.getText();
	}
	
	public String getStatus() {
		return status.getText().trim();
	}
	
	public String getCheckoutUser() {
		return checkoutUser.getText();
	}
	
	public String getCategory() {
		return category.getText().trim();
	}
	
	public String getModel() {
		return model.getText().trim();
	}
}
