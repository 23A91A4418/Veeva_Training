package StepDefinitions;

import hooks.BaseHooks;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class PIMModule {

    private WebDriverWait getWait() {
        return new WebDriverWait(BaseHooks.driver, Duration.ofSeconds(10));
    }

    @When("user navigate to PIM module")
    public void navigateToPim() {
        getWait().until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(@href, 'viewPimModule')]"))).click();
    }

    @And("user clicks Add Employee button")
    public void clickAddEmployee() {
        getWait().until(ExpectedConditions.elementToBeClickable(
                By.linkText("Add Employee"))).click();
    }

    @And("user enters first name {string} and last name {string}")
    public void enterEmployeeName(String firstName, String lastName) {
        getWait().until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//input[contains(@name,'firstName')]"))).sendKeys(firstName);
        BaseHooks.driver.findElement(By.xpath("//input[contains(@name,'lastName')]")).sendKeys(lastName);

        // Clear auto-generated Employee Id and enter a unique one
        By empIdLocator = By.xpath("//label[text()='Employee Id']/parent::div/following-sibling::div/input");
        WebElement empIdInput = BaseHooks.driver.findElement(empIdLocator);
        empIdInput.sendKeys(Keys.CONTROL + "a");
        empIdInput.sendKeys(Keys.BACK_SPACE);

        String uniqueId = String.valueOf(System.currentTimeMillis() % 1000000);
        empIdInput.sendKeys(uniqueId);
    }
    @And("user uploads employee photo")
    public void uploadEmployeePhoto() {
        By fileInput = By.cssSelector("input[type='file']");
        String photoPath = System.getProperty("user.dir") + "/src/test/resources/employee.jpg";
        BaseHooks.driver.findElement(fileInput).sendKeys(photoPath);
    }
    @And("user clicks Save button")
    public void clickSave() {
        By loader = By.cssSelector("div.oxd-form-loader");
        getWait().until(ExpectedConditions.invisibilityOfElementLocated(loader));
        getWait().until(ExpectedConditions.elementToBeClickable(
                By.xpath("//button[@type='submit']"))).click();
    }

    @Then("new employee {string} should be created")
    public void verifyEmployee(String fullName) {
        getWait().until(ExpectedConditions.urlContains("viewPersonalDetails"));
        By heading = By.xpath("//h6[normalize-space()='" + fullName + "']");
        boolean isDisplayed = getWait()
                .until(ExpectedConditions.visibilityOfElementLocated(heading))
                .isDisplayed();
        Assert.assertTrue("Employee profile not loaded for: " + fullName, isDisplayed);
    }

    @Then("required field validation error should be displayed")
    public void verifyRequiredError() {
        By errorLocator = By.xpath("//span[contains(@class,'oxd-input-field-error-message')]");
        String errorText = getWait()
                .until(ExpectedConditions.visibilityOfElementLocated(errorLocator))
                .getText();
        Assert.assertEquals("Required", errorText);
    }

    @When("user searches for employee name {string}")
    public void searchName(String name) {
        getWait().until(ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//label[text()='Employee Name']/parent::div/following-sibling::div//input")))
                .sendKeys(name);
        BaseHooks.driver.findElement(By.xpath("//button[@type='submit']")).click();
    }

    @Then("employee search results should be displayed")
    public void verifySearchResults() {
        By resultsTable = By.cssSelector("div.oxd-table-body");
        boolean isVisible = getWait()
                .until(ExpectedConditions.visibilityOfElementLocated(resultsTable))
                .isDisplayed();
        Assert.assertTrue("Search results table not visible", isVisible);
    }

    @And("user clicks the edit icon for the first employee in the results")
    public void clickEditFirstEmployee() {
        By loader = By.cssSelector("div.oxd-form-loader");
        getWait().until(ExpectedConditions.invisibilityOfElementLocated(loader));
        By editIcon = By.xpath("(//div[contains(@class,'oxd-table-card')]//i[contains(@class,'bi-pencil-fill')])[1]");
        getWait().until(ExpectedConditions.elementToBeClickable(editIcon)).click();
        getWait().until(ExpectedConditions.urlContains("viewPersonalDetails"));
    }

    @And("user updates employee's middle name to {string}")
    public void updateMiddleName(String middleName) {
        By loader = By.cssSelector("div.oxd-form-loader");
        getWait().until(ExpectedConditions.invisibilityOfElementLocated(loader));
        WebElement updateName = getWait().until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//input[contains(@name,'middleName')]")));
        updateName.sendKeys(Keys.CONTROL + "a");
        updateName.sendKeys(Keys.BACK_SPACE);
        updateName.sendKeys(middleName);
    }

    @And("user clicks the delete icon for the first employee in the results")
    public void clickDeleteFirstEmployee() {
        By loader = By.cssSelector("div.oxd-form-loader");
        getWait().until(ExpectedConditions.invisibilityOfElementLocated(loader));
        By deleteIcon = By.xpath("(//div[contains(@class,'oxd-table-card')]//button[.//i[contains(@class,'bi-trash')]])[1]");
        getWait().until(ExpectedConditions.elementToBeClickable(deleteIcon)).click();
    }

    @And("user confirms the deletion")
    public void confirmDelete() {
        By confirmButton = By.xpath("//button[normalize-space()='Yes, Delete']");
        getWait().until(ExpectedConditions.elementToBeClickable(confirmButton)).click();
    }

    @Then("success toast message {string} should be displayed")
    public void verifySuccessToast(String message) {
        By toastLocator = By.cssSelector("div.oxd-toast-content p.oxd-text--toast-message");
        String actualMessage = getWait()
                .until(ExpectedConditions.visibilityOfElementLocated(toastLocator))
                .getText();
        Assert.assertEquals("Unexpected toast message", message, actualMessage);
    }
}