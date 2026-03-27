package assertions;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

//Soft_Assert_Example
public class Soft_Assert {

    public static WebDriver driver = null;

    @Test
    public void main() throws InterruptedException {

        SoftAssert soft = new SoftAssert();

        // assertNotNull()
        soft.assertNotNull(driver, "It contain null");
        System.out.println("It doesn't contains null");

        String expected_url = "https://demowebshop.tricentis.com/";

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
        driver.get("https://demowebshop.tricentis.com/");
        Thread.sleep(2000);

        String actual_url = driver.getCurrentUrl();

        // assertEquals()
        soft.assertEquals(actual_url, expected_url, "URL is not matching");
        System.out.println("assertEquals - Checked URL");

        // assertNotEquals()
        soft.assertNotEquals(actual_url, "https://google.com", "URL should not match Google");
        System.out.println("assertNotEquals - Checked Not Equals");

        WebElement excellent = driver.findElement(By.id("pollanswers-1"));

        // assertTrue()
        excellent.click();
        soft.assertTrue(excellent.isSelected(), "assertTrue - Excellent radio button is not selected");
        System.out.println("assertTrue - Checked True condition");

        // assertFalse()
        soft.assertFalse(!excellent.isSelected(), "assertFalse - Excellent radio button should be selected");
        System.out.println("assertFalse - Checked False condition");

        driver.close();

        // VERY IMPORTANT (collect all failures)
        soft.assertAll();
    }
}