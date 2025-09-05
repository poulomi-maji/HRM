package com.orangehrm.genericscripts;

import java.io.IOException;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.orangehrm.utilities.captureDefects;

public class EventListner implements ITestListener
{
	public void onStart(ITestContext context)
	{
		System.out.println("The suite named "+context.getName()+" execution is started");
	}
	public void onfinish(ITestContext context)
	{
		System.out.println("The suite named " +context.getName()+ " execution is completed");
	}
	public void onTestStart(ITestResult result)
	{
		System.out.println("The test named "+result.getName()+" execution is started");
	}
	public void onTestSuccess(ITestResult result)
	{
		System.out.println("The test named "+result.getName()+" execution is success");
	}
	public void onTestFailure(ITestResult result)
	{
		System.out.println("The test named "+result.getName()+" execution is failed");
		
		try 
		{
			captureDefects.getDefect(result.getName());
		} 
		catch (IOException e) 
		{			
		}
	}
	
	public void onTestskipped(ITestResult result)
	{
		System.out.println("The test named "+result.getName()+" execution is skipped");
	}
}
