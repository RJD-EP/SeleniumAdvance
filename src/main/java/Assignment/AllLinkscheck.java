package Assignment;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class AllLinkscheck 
{
	    @Test
	    public void testLinks() throws InterruptedException 
	    {

	        ChromeDriver driver = new ChromeDriver();
	        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	        driver.manage().window().maximize();

	        driver.get("https://demowebshop.tricentis.com/");

	        SoftAssert soft = new SoftAssert();

	        String parent = driver.getWindowHandle();

	       
	        String[] links = {"Facebook", "Twitter", "YouTube", "Google+"};

	        for (String link : links) 
	        {
	            driver.findElement(By.linkText(link)).sendKeys(Keys.chord(Keys.CONTROL, Keys.ENTER));
	            Thread.sleep(1000);

	            Set<String> tabs = driver.getWindowHandles();
	            soft.assertTrue(tabs.size() > 1, link + " not opened");
	            
	            for (String t : tabs) {
	                if (!t.equals(parent)) {
	                    driver.switchTo().window(t);
	                    System.out.println(link + " opened " + driver.getTitle());
	                    driver.close();
	                }
	            }
	            driver.switchTo().window(parent);
	        }
	        soft.assertAll(); 
	        driver.quit();
	}
}	
