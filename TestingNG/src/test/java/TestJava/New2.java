package TestJava;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Test;

public class New2 {
    @Test
    public void raju() throws InterruptedException{
        WebDriverManager.firefoxdriver().setup();
        WebDriver driver=new FirefoxDriver();
        driver.manage().window().maximize();
        driver.get("https://maya.adityauniversity.in/");
        Thread.sleep(5000);
        driver.quit();

    }
    @Test
    public void veerara() throws InterruptedException {
        WebDriverManager.edgedriver().setup();
        WebDriver eswar=new EdgeDriver();
        eswar.manage().window().maximize();
        eswar.get("https://claude.ai/new");
        Thread.sleep(5000);
        eswar.quit();

    }


}
