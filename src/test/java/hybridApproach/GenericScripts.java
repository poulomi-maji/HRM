package hybridApproach;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public class GenericScripts {
	WebDriver driver;
	Properties p;
	
	@BeforeMethod
	public void launchBrowser() throws IOException
	{
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		FileInputStream fis = new FileInputStream("./TestData/PropertiesFile.properties");
		p = new Properties();
		p.load(fis);
		String URL = p.getProperty("testURL");
		driver.get(URL);
		
	}
	
	@AfterMethod
	public void closeBrowser()
	{
		driver.quit();
	}

}
