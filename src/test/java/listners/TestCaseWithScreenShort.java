package listners;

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


public class TestCaseWithScreenShort 
{
	public class TestCaseScreenShort extends DwsLogin implements ITestListener
	{
		@Test(priority = 0)
		public void main1()
		{
			System.out.println("I am in main 1");
		}
		
		@Test(priority = 1)
		public void main2()
		{
			System.out.println("I am in main 2");		
		}
		
		@Test(priority = 2, dependsOnMethods = "main2")
		public void main3()
		{
			System.out.println("I am in main 3");
			
//			fail();
		}
	}
}

