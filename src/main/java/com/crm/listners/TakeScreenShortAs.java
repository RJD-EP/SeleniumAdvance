package com.crm.listners;

import java.io.File;
import java.time.LocalDateTime;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.io.FileHandler;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;
import org.testng.annotations.Test;

import com.crm.BaseClass.DwsLogin;

public class TakeScreenShortAs  extends DwsLogin implements ITestListener
{
	@Override
	public void onTestStart(ITestResult result) 
	{
		System.out.println("onTestStart");
	}
	@Override
	public void onTestSuccess(ITestResult result) 
	{
		System.out.println("onTestSuccess");
	}
	@Override
	public void onTestFailure(ITestResult result) 
	{
		
		try 
		{	
			Thread.sleep(1000);
		} 
		catch (InterruptedException e) 
		{
			// TODO: handle exception
			
			e.printStackTrace();
		}
		
		System.out.println("onTestFailure");
		
		TakesScreenshot ts = (TakesScreenshot) driver;
		
		String date = LocalDateTime.now().toString().replace(":","-");
		
		File from = ts.getScreenshotAs(OutputType.FILE);
		
		File to = new File(".src\\main\\resources\\Screenshort\\"+date+".png");
		
		try 
		{
			FileHandler.copy(from,to);
			
			Thread.sleep(1000);
			
		} 
		catch (Exception e)
		{
			// TODO: handle exception
			
			e.printStackTrace();
		}
		
	}
	@Override
	public void onTestSkipped(ITestResult result) 
	{
		System.out.println("onTestSkipped");
	}
	@Override
	public void onStart(ITestContext context) 
	{
		System.out.println("onStart");
	}
	@Override
	public void onFinish(ITestContext context) 
	{
		System.out.println("onFinish");
	}
}