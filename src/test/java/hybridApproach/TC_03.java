package hybridApproach;

import org.testng.annotations.Test;

public class TC_03 extends GenericScripts {
	@Test
	public void loginaction()
	{
		//login action
		LoginPOM lp = new LoginPOM(driver);
		lp.enterUsn(p.getProperty("testUSN"));
		lp.enterPws(p.getProperty("testPSW"));
		lp.clickLgnbtn();
	}

}