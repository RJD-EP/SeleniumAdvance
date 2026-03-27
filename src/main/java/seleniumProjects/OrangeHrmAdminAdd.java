package seleniumProjects;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

import com.crm.pom.Login;


public class OrangeHrmAdminAdd 
{
	public static void main(String[] args) 
	{
		ChromeDriver driver = new ChromeDriver();
		
		driver.manage().window().maximize();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		
		driver.get("https://opensource-demo.orangehrmlive.com/");
		
		Login log = new Login(driver);
		
		log.username.sendKeys("Admin");
		
		log.password.sendKeys("admin123");
		
		log.login_button.click();
		
		driver.findElement(By.linkText("Admin")).click();
		
	}
}
