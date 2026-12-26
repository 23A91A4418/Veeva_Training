package StepsDefinition;

import hooks.BaseHook;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class LoginTest{
    WebDriver driver= BaseHook.driver;

    @Given("Open login page")
    public void loginPage() throws InterruptedException{
        driver.get("https://www.saucedemo.com/");
        Thread.sleep(2000);
    }
    @When("User enter username {string}")
    public void Username(String username){
        driver.findElement(By.id("user-name")).sendKeys(username);
    }
    @And("User enter password {string}")
    public void password(String password){
        driver.findElement(By.id("password")).sendKeys(password);
    }
    @And("User clicked login button")
    public void clickLogin(){
        driver.findElement(By.id("login-button")).click();
    }
    @Then("{string} should be displayed")
    public void result(String result){
        if (result.equals("success")) {
            Assert.assertTrue(driver.getCurrentUrl().contains("inventory"));
        } else {
            Assert.assertTrue(
                    driver.findElement(By.cssSelector("[data-test='error']")).isDisplayed()
            );
        }
    }
}
