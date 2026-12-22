package StepsDefinition;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.devtools.latest.layertree.model.StickyPositionConstraint;

public class LoginTest{
    WebDriver driver=new ChromeDriver();
    @Given("Chrome browser is launched")
    public void setUp(){
        driver.manage().window().maximize();
    }
    @When("user opens the example website")
    public void openURL(){
        driver.get("https://example.com");
    }
    @Then("page title should be {string}")
    public void getTitle(String expectedTitle){
        driver.get("https://example.com");
        String title=driver.getTitle();
        Assert.assertEquals(expectedTitle,title);
        driver.quit();
    }
    @When("Open login page")
    public void loginPage() throws InterruptedException{
        driver.get("https://www.saucedemo.com/");
        Thread.sleep(2000);
    }
    @Then("User enter correct username")
    public void enterUsername(){
        driver.findElement(By.id("user-name")).sendKeys("standard_user");
    }
    @And("User enter correct password")
    public void enterPassword(){
        driver.findElement(By.id("password")).sendKeys("secret_sauce");
    }
    @Then("User redirected to home page")
    public void clickLogin(){
        driver.findElement(By.id("login-button")).click();
    }
}
