package Assignment;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class ClickAllRadBut 
{
	@Test
	public void main() throws InterruptedException 
	{
		String email = "rajdeep.nandurkar1@gmail.com" ;
		
		String pass = "Qwertyuiop789" ;
		
	    SoftAssert soft = new SoftAssert();
		
		ChromeDriver driver = new ChromeDriver();
		
		driver.manage().window().maximize();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		
		driver.get("https://demowebshop.tricentis.com/");
		
		driver.findElement(By.xpath("//a[text()='Log in']")).click() ;
		
		driver.findElement(By.xpath("//input[@name=\"Email\"]")).sendKeys(email)  ;
		
		driver.findElement(By.xpath("//input[@name=\"Password\"]")).sendKeys(pass)  ; 
		
		driver.findElement(By.xpath("//input[@class='button-1 login-button']")).click();
		
		Thread.sleep(500);
		
		WebElement excellent = driver.findElement(By.id("pollanswers-1"));
        // assertTrue()
		//excellent.click();
		soft.assertTrue(excellent.isSelected(), "Excellent radio button is not selected");
		System.out.println("Excellent selected");
	
		WebElement good = driver.findElement(By.id("pollanswers-2"));
        // assertTrue()
		//good.click();
		soft.assertTrue(good.isSelected(), "Good radio button is not selected");
		System.out.println("Good selected");
		

		WebElement poor = driver.findElement(By.id("pollanswers-3"));
        // assertTrue()
		//poor.click();
		soft.assertTrue(poor.isSelected(), "Poor radio button is not selected");
		System.out.println("Poor selected");
		

		WebElement veryBad = driver.findElement(By.id("pollanswers-4"));
        // assertTrue()
		//veryBad.click();
		soft.assertTrue(veryBad.isSelected(), "Very Bad radio button is not selected");
		System.out.println("Very Bad selected");
  
		
		driver.findElement(By.className("ico-logout")).click();
		
		Thread.sleep(1000);
		
		driver.close();		
		
		soft.assertAll();
	}
}
