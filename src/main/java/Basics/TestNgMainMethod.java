package Basics;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class TestNgMainMethod 
{
	@Test
	public static void main() 
	{
		System.out.println("WELCOME TO JAVA SELENIUM FRAMEWORK");
		
		WebDriver driver = new ChromeDriver();
		
		driver.manage().window().maximize();
		
		driver.get("https://www.bmw.in/en/index.html");
	}
}
