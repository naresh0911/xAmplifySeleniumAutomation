package com.snipeit.tests;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import com.snipeit.genericlibrary.Constants;
import com.snipeit.genericlibrary.Driver;
import com.snipeit.genericlibrary.WebDriverCommonLibrary;
import com.snipeit.pageobjectrepository.Asset;
import com.snipeit.pageobjectrepository.Common;
import com.snipeit.pageobjectrepository.CreateNewAsset;
import com.snipeit.pageobjectrepository.Dashboard;
import com.snipeit.pageobjectrepository.History;
import com.snipeit.pageobjectrepository.Login;

public class Tests {

	// WebDriver declaration
	WebDriver driver;

	// Generic library class declaration
	WebDriverCommonLibrary wCommonLibrary;

	// Object repository classes declaration
	Common commonPage;
	CreateNewAsset createNewAssetPage;
	Login loginPage;
	Dashboard dashboardPage;
	Asset assetPage;
	History historyPage;

	@BeforeClass
	public void configBeforeClass() {

		// WebDriver initialization
		driver = Driver.getDriver();

		// Generic library class initialization
		wCommonLibrary = new WebDriverCommonLibrary();

		// Object repository classes initialization
		commonPage = PageFactory.initElements(Driver.driver, Common.class);
		createNewAssetPage = PageFactory.initElements(Driver.driver, CreateNewAsset.class);
		loginPage = PageFactory.initElements(Driver.driver, Login.class);
		dashboardPage = PageFactory.initElements(Driver.driver, Dashboard.class);
		assetPage = PageFactory.initElements(Driver.driver, Asset.class);
		historyPage = PageFactory.initElements(Driver.driver, History.class);
	}

	@Test
	public void Test1() {

		final String model = "Laptops - Macbook Pro 13\"";
		final String status = "Ready to Deploy";

		// Login to the snipeit demo
		Driver.driver.get(Constants.url);
		wCommonLibrary.waitForPageToLoad();
		wCommonLibrary.maximizeWindow();
		loginPage.login();

		// Create a new Macbook Pro 13" asset with the ready to deploy status and
		// checked out to a random user
		commonPage.createNewClick();
		commonPage.assetClick();
		final String assetTag = createNewAssetPage.getAssetTag();
		final String userSelected = createNewAssetPage.enterAssetInformation(model, status);
		String[] userArray = userSelected.split(" ");
		final String checkedoutToUser = userArray[1] + " " + userArray[0].replaceAll(",$", "");

		// Find the asset you just created in the assets list to verify it was created
		// successfully
		final String expectedCellValue = "(" + assetTag + ")" + " - "
				+ model.substring(model.indexOf('-') + 2).replaceFirst("^\\s+", "");

		dashboardPage.searchRecentActivity(assetTag);
		final String actualCellValue = dashboardPage.getItemCellValue();
		Assert.assertEquals(actualCellValue, expectedCellValue, "Asset list is not showing the asset that was created");

		// Navigate to the asset page from the list and validate relevant details from
		// the asset creation
		dashboardPage.clickCellFromRecentActivityList();

		String[] statusArray = assetPage.getStatus().split(" ");
		String actualStatus = String.join(" ", statusArray[0], statusArray[1], statusArray[2]);

		Assert.assertEquals(assetPage.getAssetTag(), assetTag, "Asset Tag is not matching");
		Assert.assertEquals(actualStatus, status, "Status is not matching");
		Assert.assertEquals(assetPage.getCheckoutUser(), checkedoutToUser, "Checkout to user is not matching");
		Assert.assertEquals(assetPage.getCategory(), model.split(" - ")[0], "Category is not matching");
		Assert.assertEquals(assetPage.getModel(), model.split(" - ")[1], "Asset Tag is not matching");

		// Validate the details in the "History" tab on the asset page
		dashboardPage.navigateToHistory();
		final String actualItemFromHistoryList = historyPage.getItemFromHistoryList();
		Assert.assertEquals(actualItemFromHistoryList, expectedCellValue, "History list details are incorrect");
	}

	@AfterClass
	public void configAfterClass() {
		driver.quit();
	}

}
