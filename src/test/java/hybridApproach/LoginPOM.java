package hybridApproach;



import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPOM {
	//declaration
	@FindBy(id = "email")
	private WebElement usn;
	@FindBy(id = "pass")
	private WebElement pws;
	@FindBy(name = "login")
	private WebElement lgnbtn;

	//initialization
	LoginPOM(WebDriver driver)
	{
		PageFactory.initElements(driver, this);
	}
	
	//utilization
	public void enterUsn(String username) {
		usn.sendKeys(username);
	}

	public void enterPws(String password) {
		pws.sendKeys(password);
	}

	public void clickLgnbtn() {
		lgnbtn.click();
	}
}
