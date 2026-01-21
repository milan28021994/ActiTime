package listeners;


import java.io.File;
import java.io.IOException;
import java.util.Calendar;
import java.util.Date;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.io.FileHandler;
import org.testng.ITestListener;
import org.testng.ITestResult;
import org.testng.Reporter;

import basetest.BaseTest;

public class Screenshot implements ITestListener
{

	@Override
	public void onTestFailure(ITestResult result)
	{
		if(result.getStatus()==2)
			Reporter.log("test case is failed", true);
		
		String methodName=result.getName();
		Date datetime =Calendar.getInstance().getTime();
		String time = datetime.toString().replace(":", "-");
		TakesScreenshot tcs=(TakesScreenshot)BaseTest.driver;
		File srcFile = tcs.getScreenshotAs(OutputType.FILE);
		
		try {
			FileHandler.copy(srcFile, new File("./failedscreenshot/"+methodName+time+".png"));
		} 
		catch (IOException e) 
		{
			e.printStackTrace();
		}
	}
	
	@Override
	public void onTestSkipped(ITestResult result)
	{
		if(result.getStatus()==3)
			Reporter.log("test skip is success", true);
		
		String methodName=result.getName();
		Date datetime =Calendar.getInstance().getTime();
		String time = datetime.toString().replace(":", "-");
		TakesScreenshot tcs=(TakesScreenshot)BaseTest.driver;
		File srcFile = tcs.getScreenshotAs(OutputType.FILE);
		
		try {
			FileHandler.copy(srcFile, new File("./skipscreenshot/"+methodName+time+".png"));
		} 
		catch (IOException e) 
		{
			e.printStackTrace();
		}
	}
	
}
