package StepDefinitions;

import hooks.BaseHooks;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class LoginTest {
    WebDriver driver= BaseHooks.driver;
    @Given("Open login page")
    public void loginPage() throws InterruptedException{
        driver.get("https://opensource-demo.orangehrmlive.com");
        Thread.sleep(2000);
    }
    @When("user enter username as {string}")
    public void enterUsername(String username){
        driver.findElement(By.name("username")).sendKeys(username);
    }
    @And("user enter password as {string}")
    public void enterPassword(String password){
        driver.findElement(By.name("password")).sendKeys(password);
    }
    @And("user clicked login button")
    public void clickLogin(){
        driver.findElement(By.xpath("//button[@type='submit']")).click();
    }
    @Then("User was directed to dashboard")
    public void dashboard() {
        WebDriverWait wait = new WebDriverWait(BaseHooks.driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.urlContains("dashboard"));
        String currentUrl = driver.getCurrentUrl();
        Assert.assertTrue("Expected dashboard URL, got: " + currentUrl,
                currentUrl.contains("dashboard"));
    }
    @Then("A error message was displayed as {string}")
    public void verifyErrorMessage(String expectedMessage) {
        By errorLocator;

        if (expectedMessage.equalsIgnoreCase("Required")) {
            errorLocator = By.cssSelector("span.oxd-input-field-error-message");
        } else {
            errorLocator = By.cssSelector("p.oxd-alert-content-text");
        }

        String actualMessage = driver.findElement(errorLocator).getText();
        Assert.assertEquals(expectedMessage, actualMessage);
    }
}
