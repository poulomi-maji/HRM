package com.orangehrm.utilities;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

import com.orangehrm.genericscripts.I_ApplicationContants;

public class ReadPropertyFile implements I_ApplicationContants
{
	
	public static String readData(String key) throws IOException
	{
		FileInputStream fis = new FileInputStream(PropertyPath);
		Properties prop = new Properties();
		prop.load(fis);
		return prop.getProperty(key); 
	}

}
