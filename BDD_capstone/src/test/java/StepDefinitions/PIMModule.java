package StepDefinitions;

import hooks.BaseHooks;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class PIMModule {
    WebDriver driver= BaseHooks.driver;
    public void navigateToPIM(){
        driver.findElement(By.xpath("//a[contains(@href, 'viewPimModule')")).click();
    }
}
