package StepDefinitions;

import hooks.BaseHooks;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class Dashboard {

    private WebDriverWait getWait() {
        return new WebDriverWait(BaseHooks.driver, Duration.ofSeconds(10));
    }

    @Then("Dashboard widget {string} should be visible")
    public void visibilityOfWidget(String widgetName) {
        By widgetLocator = By.xpath("//p[normalize-space()='" + widgetName + "']");
        boolean isVisible = BaseHooks.driver.findElement(widgetLocator).isDisplayed();
        Assert.assertTrue("Widget not visible: " + widgetName, isVisible);
    }

    @When("User clicks quick launch button {string}")
    public void clickQuickLaunch(String buttonName) {
        By buttonLocator = By.xpath("//button[@title='" + buttonName + "']");
        BaseHooks.driver.findElement(buttonLocator).click();
    }

    @Then("user should navigated to link containg {string}")
    public void verifyUrlContains(String urlPart) {
        getWait().until(ExpectedConditions.urlContains(urlPart));
        String currentUrl = BaseHooks.driver.getCurrentUrl();
        Assert.assertTrue("Expected URL containing '" + urlPart + "', got: " + currentUrl,
                currentUrl.contains(urlPart));
    }

    @When("user logs out from the user dropdown")
    public void logoutFromDropdown() {
        BaseHooks.driver.findElement(By.cssSelector("span.oxd-userdropdown-tab")).click();
        BaseHooks.driver.findElement(By.xpath("//a[normalize-space()='Logout']")).click();
    }

    @Then("user should be redirected to the login page")
    public void verifyRedirectedToLogin() {
        getWait().until(ExpectedConditions.urlContains("auth/login"));
        String currentUrl = BaseHooks.driver.getCurrentUrl();
        Assert.assertTrue("Expected login URL, got: " + currentUrl,
                currentUrl.contains("auth/login"));
    }
}