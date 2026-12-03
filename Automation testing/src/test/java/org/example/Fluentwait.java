package org.example;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.FluentWait;

import javax.lang.model.element.Element;
import java.util.NoSuchElementException;
import java.time.Duration;
public class Fluentwait {
    public  static void main(String[] args){
        WebDriver driver=new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://the-internet.herokuapp.com/login");
        FluentWait<WebDriver>wait=
                new FluentWait<>(driver)
                        .withTimeout(Duration.ofSeconds(30))
                        .pollingEvery(Duration.ofMillis(500))
                        .ignoring(NoSuchElementException.class);
        WebElement username=wait.until(id->{
            WebElement element= driver.findElement(By.id("username"));
            if(element.isDisplayed()){
                return element;
            }
            return null;
        });
        username.sendKeys("tomsmith");
        driver.findElement(By.id("password")).sendKeys("SuperSecretPassword!");
        driver.findElement(By.cssSelector("button[Type='Submit']")).click();
        System.out.println("Fluent Wait Login Completed");
    }
}
