package StepDefinitions;

import hooks.BaseHooks;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import java.io.StringReader;

public class LoginFunction {
    WebDriver driver= BaseHooks.driver;
    @Given("open a OrangeHRM login page")
    public void loginPage() throws InterruptedException{
        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
        Thread.sleep(2000);
    }
    @When("User enter username as {string}")
    public void enterUsername(String username){
        driver.findElement(By.name("username")).sendKeys(username);
    }
    @And("User enter password as {string}")
    public void enterPassword(String password){
        driver.findElement(By.name("password")).sendKeys(password);
    }
    @And("User clicked login button")
    public void clickLogin(){
        driver.findElement(By.xpath("//button[text()='Login']")).click();
    }
    @Then("User navigated to HR dashboard")
    public void Dashboard(){
        String currentUrl=driver.getCurrentUrl();
        assert currentUrl.contains("dashboard") : "Expected dashboard URL, got: " + currentUrl;
    }
}
