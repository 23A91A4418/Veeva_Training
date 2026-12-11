
package tests;


import base.BaseTest;
import pages.LoginPage;
import utilities.ExcelReader;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.io.IOException;
import java.time.Duration;
import java.util.Locale;

import org.testng.annotations.Listeners;
import listeners.TestListener;
@Listeners(TestListener.class)
public class LoginTest extends BaseTest {

    @DataProvider(name="logindata")
    public static Object[][] getLoginData() throws IOException{
        String filepath="src/test/resources/TestData.xlsx";
        return ExcelReader.readExcel(filepath,"Login");
    }
    @Test(dataProvider = "logindata")
    public void verifyLogin(String testCaseID,
                            String scenario,
                            String priority,
                            String username,
                            String password,
                            String expectedResult){
        LoginPage loginPage=new LoginPage(driver);
        System.out.println("Test Case:"+testCaseID);
        System.out.println("Scenario:"+scenario);
        loginPage.login(username,password);

        if(expectedResult.toLowerCase().contains("products page is displayed")){
            WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(15));
            wait.until(d ->d.getCurrentUrl().contains("inventory.html"));
            Assert.assertTrue(driver.getCurrentUrl().contains("inventory.html"),"login was unsuccessful");
        }else {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

            String actualError = wait.until(
                    org.openqa.selenium.support.ui.ExpectedConditions
                            .visibilityOfElementLocated(
                                    By.cssSelector("h3[data-test='error']")
                            )
            ).getText().toLowerCase();

            if (expectedResult.contains("Username-required")) {
                Assert.assertTrue(actualError.contains("username is required"));
            } else if (expectedResult.contains("Password-required")) {
                Assert.assertTrue(actualError.contains("password is required"));
            }else if (expectedResult.contains("locked-out")){
                Assert.assertTrue(actualError.contains("locked out"));
            }else {
                Assert.assertTrue(actualError.contains("do not match"),"Invalid login error was not displayed");
            }
        }
    }
}
