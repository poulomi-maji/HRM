package com.orangehrm.utilities;

import java.util.Date;

public class Timestampped 
{
	
	public static String CurrentTimeStampped()
	{
		Date date = new Date();
		String formatDate=date.toString();
		String actualDate = formatDate.replace(":", "-");
		return actualDate;
		
	}

}
