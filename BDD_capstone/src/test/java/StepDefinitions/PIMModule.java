package StepDefinitions;

import hooks.BaseHooks;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class PIMModule {
    WebDriver driver= BaseHooks.driver;
    private WebDriverWait getWait(){
        return new WebDriverWait(driver, Duration.ofSeconds(10));
    }
    @When("user navigate to PIM module")
    public void navigateToPim(){
        getWait().until(ExpectedConditions.elementToBeClickable(
        By.xpath("//a[contains(@href, 'viewPimModule')]"))).click();
    }
    @And("user clicks Add Employee button")
    public void clickAddEmployee(){
        getWait().until(ExpectedConditions.elementToBeClickable(
        By.linkText("Add Employee"))).click();
    }
    @And("user enters first name {string} and last name {string}")
    public void enterEmployeeName(String firstName,String lastName){
        getWait().until(ExpectedConditions.visibilityOfElementLocated(
        By.xpath("//input[contains(@name,'firstName')]"))).sendKeys(firstName);
        driver.findElement(By.xpath("//input[contains(@name,'lastName')]")).sendKeys(lastName);
    }
    @And("user clicks Save button")
    public void clickSave(){
        By loader = By.cssSelector("div.oxd-form-loader");
        getWait().until(ExpectedConditions.invisibilityOfElementLocated(loader));
        getWait().until(ExpectedConditions.elementToBeClickable(
                By.xpath("//button[@type='submit']"))).click();
    }
    @Then("new employee {string} should be created")
    public void verifyEmployee(String fullName){
        By heading=By.xpath("//h6[normalize-space()='" + fullName + "']");
        boolean isDisplayed=getWait().until(ExpectedConditions.visibilityOfElementLocated(
        heading)).isDisplayed();
        Assert.assertTrue("Employee profile not loaded for:"+fullName, isDisplayed);
    }
    @Then("required field validation error should be displayed")
    public void verifyRequiredError(){
        By errorLocator=By.xpath("//span[contains(@class,'oxd-input-field-error-message')]");
        String errorText=getWait().until(ExpectedConditions.visibilityOfElementLocated(errorLocator)).getText();
        Assert.assertEquals("Required",errorText);
    }
    @When("user searches for employee name {string}")
    public void searchName(String name){
        getWait().until(ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//label[text()='Employee Name']/parent::div/following-sibling::div//input")))
                .sendKeys(name);
        BaseHooks.driver.findElement(By.xpath("//button[@type='submit']")).click();
        By empIdLocator = By.xpath("//label[text()='Employee Id']/parent::div/following-sibling::div/input");
        WebElement empIdInput = BaseHooks.driver.findElement(empIdLocator);
        empIdInput.sendKeys(Keys.CONTROL + "a");
        empIdInput.sendKeys(Keys.BACK_SPACE);

        String uniqueId = String.valueOf(System.currentTimeMillis() % 1000000);
        empIdInput.sendKeys(uniqueId);
    }
    @Then("employee search results should be displayed")
    public void verifySearchResults() {
        By resultsTable = By.cssSelector("div.oxd-table-body");
        boolean isVisible = getWait()
                .until(ExpectedConditions.visibilityOfElementLocated(resultsTable))
                .isDisplayed();
        Assert.assertTrue("Search results table not visible", isVisible);
    }
}
