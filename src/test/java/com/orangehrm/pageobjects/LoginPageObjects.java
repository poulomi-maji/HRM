package com.orangehrm.pageobjects;



import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.orangehrm.utilities.PageInitializer;



public class LoginPageObjects extends PageInitializer {
	
	@FindBy(name = "username")
	private WebElement usnTF;
	@FindBy(name = "password")
	private WebElement pswTF;
	@FindBy(xpath = " //button[text()=' Login ']")
	private WebElement lgnBtn;
	
	public LoginPageObjects(WebDriver driver)
	{
		super(driver);
	}
	
//	{
//		PageFactory.initElements(driver, this);
//	}
	
	public void enterUsnTF(String usn) {
		usnTF.sendKeys(usn);
	}
	
	public void enterPswTF(String psw) {
		pswTF.sendKeys(psw);
	}
	public void clickLgnBtn() {
		lgnBtn.click();
	}
	

}
