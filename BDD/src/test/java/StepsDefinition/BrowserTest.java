package StepsDefinition;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.Assert;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class BrowserTest {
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
}
