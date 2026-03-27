package Assignment;

import static org.testng.Assert.assertTrue;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class GiftCardPresent 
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
		
		driver.findElement(By.xpath("//input[@class='button-2 product-box-add-to-cart-button']")).click();
		Thread.sleep(1000);
		
		driver.findElement(By.xpath("//input[@id='giftcard_2_RecipientName']")).sendKeys("Rohit") ;
		Thread.sleep(1000);
		
		driver.findElement(By.className("recipient-email")).sendKeys("Rohit@gmail.com");
		Thread.sleep(1000);
		
		driver.findElement(By.id("add-to-cart-button-2")).click();
		Thread.sleep(1000);
		
		driver.findElement(By.linkText("Shopping cart")).click();
		
		WebElement ele3 = driver.findElement( By.xpath( "(//a[text()='$25 Virtual Gift Card'])[2]"));
		
		 assertTrue( ele3.isDisplayed(),"Element not added to the cart");
		 
		 System.out.println("Element added to the cart");
		 
		 Thread.sleep( 2000);
		 
		 List<WebElement> elements = driver.findElements( By.xpath( "//input[@name='removefromcart']"));
		 
			for(WebElement ele:elements) 
			{
				ele.click();
				Thread.sleep( 1000);
			}
			
			driver.findElement( By.xpath( "//input[@value='Update shopping cart']")).click();
	}
}	
