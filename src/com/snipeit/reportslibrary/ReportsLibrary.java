package com.snipeit.reportslibrary;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.events.EventFiringDecorator;
import org.openqa.selenium.support.events.WebDriverListener;
import com.google.common.io.Files;
import com.snipeit.genericlibrary.Driver;

public class ReportsLibrary {
public void takeScreenshot(String fileName) throws IOException {
	    
	    WebDriverListener listener = new WebDriverListener() {
		};
	    WebDriver driver = new EventFiringDecorator<>(listener).decorate(Driver.driver);

	    // If not using a listener, just stick with your original driver
	    TakesScreenshot screenshotDriver = (TakesScreenshot) driver;
	    File srcImg = screenshotDriver.getScreenshotAs(OutputType.FILE);

	    File destImg = new File("C:\\Workspace\\PlanitTechAssessment\\Screenshots\\" + fileName + ".jpg");
	    Files.copy(srcImg, destImg);
	}
}
