package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Frame {
    public static void main(String[] args) throws InterruptedException{
        WebDriver driver=new ChromeDriver();
        driver.get("https://the-internet.herokuapp.com/nested_frames");
        Thread.sleep(3000);
        driver.switchTo().frame("frame-left");
        String text=driver.findElement(By.tagName("body")).getText();

        System.out.println("LeftFrame Text: "+text);
        driver.switchTo().parentFrame();
        Thread.sleep(5000);
        driver.switchTo().frame("frame-middle");
        String middleText=driver.findElement(By.id("content")).getText();
        System.out.println("Middle Frame:"+middleText);
        Thread.sleep(5000);
        driver.switchTo().defaultContent();
        driver.quit();
    }
}
