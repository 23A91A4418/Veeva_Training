package org.example;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import static java.lang.Thread.sleep;

public class Alerts {
    public static void main(String[] args) throws InterruptedException{
        WebDriver driver=new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://the-internet.herokuapp.com/javascript_alerts");
        driver.findElement(By.xpath("//button[text()='Click for JS Alert']")).click();
        Alert alert=driver.switchTo().alert();
        sleep(3000);
        alert.accept();
        driver.findElement(By.xpath("//button[text()='Click for JS Confirm']")).click();
        Alert confirm=driver.switchTo().alert();
        System.out.println("Confirm Text:"+confirm.getText());
        sleep(3000);
        confirm.dismiss();
        driver.findElement(By.xpath("//button[text()='Click for JS Prompt']")).click();
        Alert prompt=driver.switchTo().alert();
        System.out.println("Prompt text: "+prompt.getText());
        sleep(5000);
        prompt.sendKeys("Hello selenium");
        sleep(5000);
        prompt.accept();
        driver.quit();
    }
}
