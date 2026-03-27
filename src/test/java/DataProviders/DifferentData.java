package DataProviders;

import org.openqa.selenium.By;
import org.openqa.selenium.By.ByCssSelector;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class DifferentData 
{
	@DataProvider(name = "dwslogin")
	public Object[][] sender()
	{
		Object[][]obj = new Object[3][2];
		
		obj[0][0]="admin01@gmail.com";
		
		obj[0][1]="admin01";
		
		obj[1][0]="admin01@gmail.com";
		
		obj[1][1]="admin01";
		
		obj[2][0]="admin01@gmail.com";
		
		obj[2][1]="admin01";
		return obj;
	
	}
		@Test(dataProvider = "dwslogin")
		public void reciever(String username,String password) throws InterruptedException
		{
			WebDriver driver=new ChromeDriver();
			
			driver.manage().window().maximize();
			
			driver.get("https://demowebshop.tricentis.com/");
			
			driver.findElement(By.className("ico-login")).click();
			
			Thread.sleep(2000);
			
			driver.findElement(By.id("Email")).sendKeys(username);
			
			Thread.sleep(2000);
			
			driver.findElement(By.id("Password")).sendKeys(password);
			
			Thread.sleep(2000);
			
			driver.findElement(By.cssSelector(".button-1.login-button")).click();
			
			Thread.sleep(2000);

			driver.close();
			
			
		}
	}
