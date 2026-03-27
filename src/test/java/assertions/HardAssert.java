package assertions;

import static org.testng.Assert.assertNotNull;
import static org.testng.Assert.assertNull;

//import static org.testng.Assert.assertEquals;
//import static org.testng.Assert.assertFalse;
//import static org.testng.Assert.assertNotEquals;
//import static org.testng.Assert.assertTrue;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class HardAssert 
{	
	public static WebDriver driver = null; 
	@Test
	public void main() throws InterruptedException
	{
		//method 5
//		assertNull(driver,"it doesnot contain null");
//		
//		System.out.println("it contains null");
		
		String expected_url = "https://demowebshop.tricentis.com";
		
		driver = new ChromeDriver();
		
		assertNotNull(driver,"contains null");
		
		driver.manage().window().maximize();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		
		driver.get("https://demowebshop.tricentis.com/");
		
		Thread.sleep(2000);
		
		String actual_url = driver.getCurrentUrl();
		
		//method 1
		//assertEquals(expected_url, actual_url);
		
		//method 2 
		//assertNotEquals(actual_url, expected_url);
		
		System.out.println("I am in dws");
		
		WebElement excellent = driver.findElement(By.id("pollanswers-1"));
		
		excellent.click();
		//method 3 
		//assertTrue(excellent.isSelected(),"excellent radio button is selected");
		
		//method 4
		//assertFalse(excellent.isSelected(),"excellent radio button is selected");
		
		//fail is already used before 
		
	}
}
