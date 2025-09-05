package com.orangehrm.pageobjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import com.orangehrm.utilities.PageInitializer;

public class PIMPageObjects extends PageInitializer
{
	
	@FindBy(linkText = "Add Employee")
	private WebElement AddEmpBtn;
	@FindBy(name = "firstName")
	private WebElement fnTF;
	@FindBy(name = "middleName")
	private WebElement mnTF;
	@FindBy(name = "lastName")
	private WebElement lnTF;
	@FindBy(xpath = "//button[@type='submit']")
	private WebElement saveBtn;
	
	public PIMPageObjects(WebDriver driver)
	{
		super(driver);
	}
//	{
//		PageFactory.initElements(driver, this);
//	}
	public void addEmpBtn()
	{
		AddEmpBtn.click();
	}
	public void fn(String fn)
	{
		fnTF.sendKeys(fn);
	}
	public void fn()
	{
		fnTF.clear();
	}
	public void mn(String mn)
	{
		mnTF.sendKeys(mn);
	}
	public void mn()
	{
		mnTF.clear();
	}
	public void ln(String ln)
	{
		lnTF.sendKeys(ln);
	}
	public void ln()
	{
		lnTF.clear();
	}
	public void saveBtn() 
	{
		saveBtn.click();
	}
	
}
