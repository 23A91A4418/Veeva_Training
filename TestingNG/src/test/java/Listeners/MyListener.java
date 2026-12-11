package Listeners;

import org.testng.ITestListener;
import org.testng.ITestResult;
import org.openqa.selenium.*;
import org.openqa.selenium.io.FileHandler;
import java.io.File;

public class MyListener implements ITestListener {

    public void onTestFailure(ITestResult result) {

        WebDriver driver = (WebDriver)
                result.getTestContext()
                        .getAttribute("driver");

        try {

            File source = ((TakesScreenshot) driver)
                    .getScreenshotAs(OutputType.FILE);

            File folder = new File("screenshots");
            folder.mkdirs();

            File destination = new File(
                    folder, result.getName() + ".png");

            FileHandler.copy(source, destination);

            System.out.println("Screenshot captured!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}