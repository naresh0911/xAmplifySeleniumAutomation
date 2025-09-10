package com.advantagedemo.genericlibrary;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class Driver {

public static WebDriver driver;
	
	public static WebDriver getDriver(){
		if(Constants.browser.equals("chrome")){
			driver = new ChromeDriver();
		} else if(Constants.browser.equals("edge")){
			System.setProperty("webdriver.edge.driver", "C:\\Workspace\\PlanitTechAssessment\\Drivers\\msedgedriver.exe");
			driver = new EdgeDriver();
		}
		
		return driver;
	}
}
