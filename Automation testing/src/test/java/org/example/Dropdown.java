package org.example;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
public class Dropdown {
    public static void main(String[] args) throws  InterruptedException{
        WebDriver driver=new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://the-internet.herokuapp.com");
        driver.findElement(By.xpath("//a[.='Dropdown']")).click();
        Thread.sleep(3000);
        Select course=new Select(driver.findElement(By.xpath("//select[@id='dropdown']")));
        course.selectByVisibleText("Option 1");
        course.selectByIndex(2);
    }
}
