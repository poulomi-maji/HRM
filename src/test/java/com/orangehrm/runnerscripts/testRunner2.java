package com.orangehrm.runnerscripts;

import org.testng.annotations.Test;

import com.orangehrm.genericscripts.BasePage;

public class testRunner2 extends BasePage
{
	@Test
	public void testcase1() throws InterruptedException
	{
		db.PIMBtn();
		pim.addEmpBtn();
		pim.fn("Oreo");
		pim.fn();
		Thread.sleep(1000);
		pim.mn("Cookies");
		pim.mn();
		pim.ln("Icecream");
		pim.ln();
		
		System.out.println("===cleared===");



	}
	

}
