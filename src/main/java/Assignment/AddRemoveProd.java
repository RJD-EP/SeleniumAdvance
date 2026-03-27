package Assignment;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class AddRemoveProd 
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
		Thread.sleep(500);
		
		driver.findElement(By.xpath("//input[@name=\"Password\"]")).sendKeys(pass)  ; 
		Thread.sleep(500);
		
		driver.findElement(By.xpath("//input[@class='button-1 login-button']")).click();
		Thread.sleep(500);
		
		driver.findElement(By.xpath("//a[contains(text(),'Digital downloads')]")).click();
		
		driver.findElement(By.xpath("(//input[@class='button-2 product-box-add-to-cart-button'])[1]")).click();
		Thread.sleep(500);
		
		driver.findElement(By.xpath("(//input[@class='button-2 product-box-add-to-cart-button'])[2]")).click();
		Thread.sleep(500);
		
		driver.findElement(By.xpath("(//input[@class='button-2 product-box-add-to-cart-button'])[3]")).click();
		Thread.sleep(500);
		
		driver.findElement(By.className("ico-cart")).click();
		
		WebElement prod2 = driver.findElement(By.xpath("(//input[@name = 'removefromcart'])[2]"));
		prod2.click();
		Thread.sleep(500);
		soft.assertTrue(prod2.isSelected(), "Max price 1 not removed sucessfully");
		System.out.println("Max price 1 removed sucessfully");

		driver.findElement(By.xpath("(//input[@name = 'updatecart'])")).click();
		
		List<WebElement>elements= driver.findElements(By.xpath("//input[@name = 'removefromcart']"));
		
		for (WebElement ele : elements) 
		{
			ele.click();
			
			Thread.sleep(1000);
		}
		
		driver.findElement(By.xpath("(//input[@name = 'updatecart'])")).click();
		
		Thread.sleep(1000);
		
		driver.findElement(By.className("ico-logout")).click();
		
		driver.close();
		
		soft.assertAll();

	}
}