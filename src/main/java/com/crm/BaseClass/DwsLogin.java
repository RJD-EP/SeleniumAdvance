package com.crm.BaseClass;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class DwsLogin 
{
public static ChromeDriver driver = new ChromeDriver();
	@Test
	@BeforeClass
	public static void preCondition() throws InterruptedException 
	{	
		driver.manage().window().maximize();
		
		Thread.sleep(2000);
		
		driver.get("https://demowebshop.tricentis.com/");
		
	}
	@Test(priority = 0)
	@BeforeMethod
	public static void login() throws InterruptedException 
	{
		driver.findElement(By.className("ico-login")).click();
		
		driver.findElement(By.id("Email")).sendKeys("rajdeep.nandurkar@gmail.com");
		
		driver.findElement(By.name("Password")).sendKeys("Qwertyuiop789");
		
		driver.findElement(By.cssSelector(".button-1.login-button")).click();
		
	}
	@Test(priority = 1)
	@AfterMethod
	public static void logout() throws InterruptedException 
	{
		Thread.sleep(2000);
		
		driver.findElement(By.linkText("Log out")).click();
	}
	@Test(priority = 2)
	@AfterClass
	public static void postCondition() throws InterruptedException 
	{
		Thread.sleep(2000);
		
		driver.quit();
	}
}

