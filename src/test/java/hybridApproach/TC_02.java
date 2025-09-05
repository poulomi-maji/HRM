package hybridApproach;

import org.testng.annotations.Test;

public class TC_02 extends GenericScripts {
	@Test
	public void getUrl() {
		
		//fetch the current url
		String url = driver.getCurrentUrl();
		System.out.println(url);
	}

}
