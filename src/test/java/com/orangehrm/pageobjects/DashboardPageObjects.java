package com.orangehrm.pageobjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.orangehrm.utilities.PageInitializer;

public class DashboardPageObjects extends PageInitializer
{
	@FindBy(xpath = "//p[@class='oxd-userdropdown-name']")
	private WebElement profileIcon;
	@FindBy(xpath = "//a[text()='Logout']")
	private WebElement logoutOpt;
	@FindBy(xpath = "//span[.='PIM']")
	private WebElement PIMbtn;
	
	public DashboardPageObjects(WebDriver driver)
	{
		super(driver);
	}
	
	public void profile() {
		profileIcon.click();
	}
	
	public void logoutOption() {
		logoutOpt.click();
	}
	
	public void PIMBtn() {
		PIMbtn.click();
	}
	
}
