package Basics;

import java.time.Duration;

import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Ignore;
import org.testng.annotations.Test;

public class Priorizaton 
{
	@Test(priority = 5)
	public void buga() 
	{
		ChromeDriver driver = new ChromeDriver();
		
		driver .manage().window().maximize();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		
		driver.get("https://www.bugatti.com/");
	
		driver.close();
	}
	
	@Test(priority = -0)
	@Ignore
	public void bmw() 
	{
		ChromeDriver driver = new ChromeDriver();
		
		driver .manage().window().maximize();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		
		driver.get("https://www.bmw-bavariamotors.in/");
		
		driver.close();

	}
	@Test(priority = 2)
	public void vw() 
	{
		ChromeDriver driver = new ChromeDriver();
		
		driver .manage().window().maximize();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		
		driver.get("https://www.volkswagen.co.in/en.html");
		
		driver.close();

	}
}
