package Listeners;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.*;
import org.testng.annotations.Listeners;

@Listeners(MyListener.class)
public class ScreenshotCaptureTest {

    WebDriver driver;

    @BeforeMethod
    public void setup() {

        driver = new ChromeDriver();

        driver.manage().window().maximize();

        driver.get("https://www.saucedemo.com/");

        Reporter.getCurrentTestResult()
                .getTestContext()
                .setAttribute("driver", driver);
    }

    @Test
    public void validLogin() {

        driver.findElement(By.id("user-name"))
                .sendKeys("standard_user");

        driver.findElement(By.id("password"))
                .sendKeys("secret_sauce");

        driver.findElement(By.id("login-button"))
                .click();

        Assert.assertTrue(
                driver.getCurrentUrl().contains("inventory.html")
        );
    }

    @Test
    public void invalidLogin() {

        driver.findElement(By.id("user-name"))
                .sendKeys("wrong_user");

        driver.findElement(By.id("password"))
                .sendKeys("wrong_password");

        driver.findElement(By.id("login-button"))
                .click();

        // Intentionally fail to demonstrate Listener
        Assert.assertTrue(
                driver.getCurrentUrl().contains("inventory.html")
        );
    }

    @AfterMethod
    public void tearDown() {

        if (driver != null) {
            driver.quit();
        }
    }
}