package Basics;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class Launch 
{
	@Test
	public static void main(String[] args) 
	{
		ChromeDriver driver = new ChromeDriver();
		
		//WebDriver web = new ChromeDriver();
		
		driver.get("https://www.bmw.in/en/index.html");
		
		
	}
}
