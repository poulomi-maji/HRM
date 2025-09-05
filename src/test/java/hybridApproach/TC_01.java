package hybridApproach;




import org.testng.Assert;
import org.testng.annotations.Test;

public class TC_01 extends GenericScripts {
	@Test
	public void fetchtitle()
	{
		//fetch the title
		String Title = driver.getTitle();
		System.out.println(Title);
		Assert.fail();
	}

}
