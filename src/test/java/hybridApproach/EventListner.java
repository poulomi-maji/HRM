package hybridApproach;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

public class EventListner implements ITestListener
{
	public void onStart(ITestContext context) {
		System.out.println("===Execution is started===");
	}
	public void onFinish(ITestContext context)
	{
		System.out.println("===Execution completed===");
	}
	public void onTestStart(ITestResult result)
	{
		System.out.println("===Execution started and TC name is " + result.getName());
	}
	public void onTestFailure(ITestResult result)
	{
		System.out.println("===Execution Failed and TC name is " + result.getName());
	}
	public void onTestSkipped(ITestResult result)
	{
		System.out.println("===Execution Skipped and TC name is " + result.getName());
	}
}
