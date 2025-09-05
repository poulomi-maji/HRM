package com.orangehrm.runnerscripts;

import org.testng.annotations.Test;

import com.orangehrm.genericscripts.BasePage;

public class testrunner extends BasePage {
	@Test
	public void tc()
	{
		db.PIMBtn(); //click on pim btn
		pim.addEmpBtn();//click on add emp
		pim.fn("Mango"); // enter first name
		pim.mn("Sweet"); // enter middle name
		pim.ln("Yogurt"); //enter last name
		pim.saveBtn(); //click on save button
		System.out.println("==execute==");
	
	}

}
