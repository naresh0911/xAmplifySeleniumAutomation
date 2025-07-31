package com.snipeit.pageobjectrepository;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import com.snipeit.genericlibrary.Driver;
import com.snipeit.genericlibrary.WebDriverCommonLibrary;

public class CreateNewAsset extends WebDriverCommonLibrary {

	@FindBy(id = "select2-company_select-container")
	private WebElement companyDropdown;

	@FindBy(id = "asset_tag")
	private WebElement assetTagText;

	@FindBy(xpath = "//input[contains(@id,'serials')]")
	private WebElement serialTextbox;

	@FindBy(id = "select2-model_select_id-container")
	private WebElement modelDropdown;

	@FindBy(id = "select2-status_select_id-container")
	private WebElement statusDropdown;

	@FindBy(css = "input[value='user']")
	private WebElement checkoutToUserOption;

	@FindBy(id = "select2-assigned_user_select-container")
	private WebElement checkoutToUserDropdown;
	
	@FindBy(css = "input.select2-search__field")
	private WebElement checkoutToUserTextField;

	@FindBy(id = "notes")
	private WebElement notesTextArea;

	@FindBy(id = "select2-rtd_location_id_location_select-container")
	private WebElement defaultLocationDropdown;

	@FindBy(id = "submit_button")
	private WebElement saveButton;

	public void selectCompany(final String company) {
		companyDropdown.click();
		Driver.driver.findElement(By.xpath("//div[text()='" + company + "']")).click();

	}

	public String getAssetTag() {
		return assetTagText.getAttribute("value");
	}

	public void enterSerialText(final String serial) {
		serialTextbox.sendKeys(serial);
	}

	public void modelSelect(final String model) {
		modelDropdown.click();
		Driver.driver.findElement(By.xpath("//div[text()='" + model + "']")).click();
	}

	public void statusSelect(final String status) {
		statusDropdown.click();
		Driver.driver.findElement(By.xpath("//li[text()='" + status + "']")).click();
	}

	public String checkoutToUserSelect() {
		checkoutToUserDropdown.click();
		checkoutToUserTextField.sendKeys("Admin");
		Driver.driver.findElement(By.xpath("//div[contains(text(),'User, Admin')]")).click();
		
		return checkoutToUserDropdown.getAttribute("title");
		
	}

	public void enterNotes(final String notes) {
		notesTextArea.sendKeys(notes);
	}

	public void selectDefaultLocation(final String location) {
		defaultLocationDropdown.click();
		Driver.driver.findElement(By.xpath("//div[contains(text(),'" + location + "')]")).click();
	}

	public void saveButtonClick() {
		saveButton.click();
		waitForPageToLoad();
	}

	public String enterAssetInformation(final String model, final String status) {
		modelSelect(model);
		statusSelect(status);
		final String checkedOutToUser = checkoutToUserSelect();
		saveButtonClick();
		return checkedOutToUser;
	}

}
