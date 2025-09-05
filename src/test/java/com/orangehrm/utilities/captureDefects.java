package com.orangehrm.utilities;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.io.FileHandler;

import com.orangehrm.genericscripts.BasePage;

public class captureDefects extends BasePage
{
	public static void getDefect(String fileName) throws IOException
	{
		TakesScreenshot ts = (TakesScreenshot)driver;
		File temp = ts.getScreenshotAs(OutputType.FILE);
		File perm = new File(screenshotsPath + fileName +" "+ Timestampped.CurrentTimeStampped() +".png");
		FileHandler.copy(temp, perm);
		
	}

}
