package com.snipeit.pageobjectrepository;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import com.snipeit.genericlibrary.Driver;
import com.snipeit.genericlibrary.WebDriverCommonLibrary;

public class Dashboard extends WebDriverCommonLibrary {

	@FindBy(xpath = "//div[h2[text()='Recent Activity']]/following-sibling::div//input[@placeholder='Search']")
	private WebElement searchRecentActivityTextField;

	@FindBy(xpath = "//div[h2[text()='Recent Activity']]/following-sibling::div//tr[2]/td[5]//a")
	private WebElement recentActivityListCellValue;

	public void searchRecentActivity(final String searchText) {
		searchRecentActivityTextField.clear();
		searchRecentActivityTextField.sendKeys(searchText);
	}

	public String getItemCellValue() {
		return recentActivityListCellValue.getText();
	}

	public void clickCellFromRecentActivityList() {
		waitForXpathPresent("//div[h2[text()='Recent Activity']]/following-sibling::div//tr[2]/td[5]//a");
		int count=0;
		while(count<3) {
			try {
				recentActivityListCellValue.click();
				break;
			}
			catch(Exception e) {
				count++;
			}
		}
		
		waitForPageToLoad();
	}

	public void navigateToHistory() {
		Driver.driver.findElement(By.xpath("//a[@href='#history']")).click();
		waitForPageToLoad();
	}
}
