package org.example;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import javax.swing.*;

public class MouseActions {
    public static void main(String[] args) throws InterruptedException{
        WebDriver driver=new ChromeDriver();
        driver.get("https://the-internet.herokuapp.com/hovers");
        driver.manage().window().maximize();
        Thread.sleep(2000);
        WebElement image=driver.findElement(By.xpath("(//div[@class='figure'])[1]"));
        Actions act=new Actions(driver);
        act.moveToElement(image).perform();
        Thread.sleep(2000);
        WebElement name=driver.findElement(By.xpath("(//h5)[1]"));
        System.out.println("User Name: "+name.getText());
        driver.findElement(By.xpath("(//a[text()='View profile'])[1]")).click();
        Thread.sleep(2000);
        driver.quit();
    }
}
