package com.snipeit.genericlibrary;

import java.time.Duration;
import java.util.Random;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class WebDriverCommonLibrary {
	private static int THIRTY = 30;
	private static WebDriverWait wait = new WebDriverWait(Driver.driver, Duration.ofSeconds(THIRTY));
	
	public void waitForPageToLoad(){
		Driver.driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(THIRTY));
	}
	
	public void waitForXpathPresent(String weXpath){
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(weXpath)));
	}
	
	public void waitForCssSelectorPresent(String cssSelector){
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(cssSelector)));
	}
	
	public void waitForElementsPresent(String cssSelector){
		wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(By.cssSelector(cssSelector)));
	}
	
	
	public void waitForLinkTextPresent(String linkName){
		wait.until(ExpectedConditions.presenceOfElementLocated(By.linkText(linkName)));
	}
	
	public boolean waitForInvisibilityOfElementLocated(String cssSelector) {
		return wait.until(ExpectedConditions.invisibilityOfElementLocated(By.cssSelector(cssSelector)));
		
	}
	
	public void select(WebElement selWe, String text){
		Select sel = new Select(selWe);
		sel.selectByVisibleText(text);
	}
	
	public void select(WebElement selWe, int index){
		Select sel = new Select(selWe);
		sel.selectByIndex(index);
	}
	
	public void acceptAlert(){
		Alert alert = Driver.driver.switchTo().alert();
		alert.accept();
	}
	
	public void dismissAlert(){
		Alert alert = Driver.driver.switchTo().alert();
		alert.dismiss();
	}
	
	public long randomNumber() {
		Random random = new Random();
		long randomNum = random.nextInt(10000);
		return randomNum;
	}
	
	public void maximizeWindow() {
		Driver.driver.manage().window().maximize();
	}
}
