package Assignment;

import static org.testng.Assert.assertEquals;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class AllGiftCard 
{
	@Test
	public void test1() throws InterruptedException {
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
		
		driver.findElement(By.xpath("//a[contains(text(),'Gift Cards')]")).click();
		Thread.sleep(2000);
		
		List<WebElement> card=driver.findElements(By.xpath("//div[@class='product-item']"));
		int count=0;
		for (WebElement ele : card) 
		{
			ele.click();
			
			Thread.sleep(1000);	
			
			driver.findElement(By.xpath("//input[@class='recipient-name']")).sendKeys("Ram");
			
			
			List<WebElement>email1=driver.findElements(By.xpath("//input[@class='recipient-email']"));
			
			 if (email1.size() > 0) 
			 {
			        assertEquals(email1.size(), 1);
			        
			        email1.get(0).sendKeys("jar@gmail.com");
			    } 
			 else 
			    {
			        assertEquals(email1.size(), 0);
			    }

			
			driver.findElement(By.xpath("//input[@value='Add to cart']")).click();
			
			count++;
			
			Thread.sleep(1000);
			
			driver.navigate().back();
			
			Thread.sleep(1000);
		}
		
		driver.findElement(By.linkText("Shopping cart")).click();
		
		Thread.sleep(3000);
		
		List<WebElement> cartItems=driver.findElements(By.name("removefromcart"));
		
		assertEquals(cartItems.size(), count);
		
		for (WebElement ele : cartItems) 
		{
			ele.click();
			
			Thread.sleep(3000);
		}
		driver.findElement(By.name("updatecart")).click();
		
		Thread.sleep(1000);
		
		driver.findElement(By.linkText("Log out")).click();
		
		Thread.sleep(1000);
		
		driver.close();
}

}
