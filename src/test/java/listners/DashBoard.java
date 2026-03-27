package listners;


import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

@Listeners(com.crm.listners.Sample.class)
public class DashBoard 
{
@Test
	public  void main1() throws InterruptedException
	{
	WebDriver driver = new ChromeDriver();
	
	driver.manage().window().maximize();
	
	driver.get("https://www.bmw.in/en/index.html");
	
	Thread.sleep(1000);
	
	driver.close();
			
	
  }
}
