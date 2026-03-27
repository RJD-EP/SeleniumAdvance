package DataDrivenTesting;

import org.testng.annotations.Parameters;
import org.testng.annotations.Test;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class Parametarization
{
    public static WebDriver driver;

    @Test
    @Parameters("browser")
    public void main1(String browser)
    {
        if (browser.equalsIgnoreCase("chrome")) {
            driver = new ChromeDriver();
        }
        else if (browser.equalsIgnoreCase("edge")) {
            driver = new EdgeDriver();
        }
        else if (browser.equalsIgnoreCase("firefox")) {
            driver = new FirefoxDriver();
        }

        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));

        driver.get("https://demowebshop.tricentis.com/");

        driver.findElement(By.className("ico-login")).click();
        driver.findElement(By.id("Email")).sendKeys("aniket21@gmail.com");
        driver.findElement(By.id("Password")).sendKeys("123456");
    }
}