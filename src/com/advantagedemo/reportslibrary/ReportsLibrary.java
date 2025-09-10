package com.advantagedemo.reportslibrary;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import com.advantagedemo.genericlibrary.Driver;

public class ReportsLibrary {

	public void takeScreenshot(String fileName) {
		try {
			WebDriver driver = Driver.driver; // Ensure this is your active WebDriver instance

			// Take screenshot
			File srcImg = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);

			// Define destination path
			File destImg = new File("C:\\Workspace\\XAmplifyAssessment\\Screenshots\\" + fileName + ".jpg");
			destImg.getParentFile().mkdirs(); // Create directory if it doesn't exist

			// Copy file using Path API
			Path sourcePath = srcImg.toPath();
			Path targetPath = destImg.toPath();
			Files.copy(sourcePath, targetPath, StandardCopyOption.REPLACE_EXISTING);

			System.out.println("Screenshot saved to: " + targetPath);
		} catch (IOException e) {
			System.err.println("Failed to save screenshot: " + e.getMessage());
		}
	}

}
