package TestingFeatures;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class CrossBrowserTesting 
{
	public static WebDriver driver = null;
	
	public void main() throws InterruptedException 
	{
		String browser = "firefox";
		
		if (browser.equals("chrome")) 
		{
			driver = new ChromeDriver();
		}
		
		if (browser.equals("edge")) 
		{
			driver = new EdgeDriver();
		}
		
		if (browser.equals("firefox")) 
		{
			driver = new FirefoxDriver();
		}
		if (browser.equals("edge")) 
		{
			driver = new EdgeDriver();
		}
		
		driver.manage().window().maximize();
		
		Thread.sleep(1000);
		
		driver.get("https://demowebshop.tricentis.com/");
	}
}
