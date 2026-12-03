package org.example;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.WebElement;
import java.time.Duration;

public class ExplicitWait {
    public static void main(String[] args){
        WebDriver driver=new ChromeDriver();
        driver.get("https://the-internet.herokuapp.com/login");
        WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement username=wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("username")));
        username.sendKeys("tomsmith");
        WebElement password=wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("password")));
        password.sendKeys("SuperSecretPassword!");
        WebElement loginButton=wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("button[type='submit']")));
        loginButton.click();
        WebElement message=wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("flash")));
        System.out.println("Message:"+message.getText());

    }
}
