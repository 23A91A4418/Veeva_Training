package DataProviders;

import junit.framework.Assert;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;

public class Dataprovider {
    WebDriver driver;
    WebDriverWait wait;
    @BeforeMethod
    public void setup(){
        driver=new ChromeDriver();
        driver.manage().window().maximize();
        wait=new WebDriverWait(driver, Duration.ofSeconds(10));
        driver.get("https://www.saucedemo.com/");
    }
    @Test(dataProvider = "ExcelData")
    public void  testLogin(String username, String password, String expectedResult){
        System.out.println("Testing: ["+username+"]/["+password+"]expected="+expectedResult);
        driver.findElement(By.id("user-name")).sendKeys(username);
        driver.findElement(By.id("password")).sendKeys(password);
        driver.findElement(By.id("login-button")).click();
        String actualResult;
        if(driver.getCurrentUrl().contains("inventory.html")){
            actualResult="sucess";
        }else{
            actualResult="failure";
        }
        Assert.assertEquals(actualResult, expectedResult);
    }
    @DataProvider(name="ExcelData")
    Object[][] getData() throws IOException{
        FileInputStream file=new FileInputStream("C:\\Users\\harsha vashi\\Desktop\\Veeva_Training\\TestingNG\\src\\test\\resources\\LoginData.xlsx");
        Workbook workbook=new XSSFWorkbook(file);
        Sheet sheet=workbook.getSheetAt(0);
        int rows= sheet.getLastRowNum();
        int cols=sheet.getRow(0).getLastCellNum();
        Object[][] data=new Object[rows][cols];
        DataFormatter formatter=new DataFormatter();
        for(int i=1;i<=rows;i++){
            for(int j=0;j<cols;j++){
                data[i-1][j]=formatter.formatCellValue(sheet.getRow(i).getCell(j));
            }
        }
        workbook.close();
        file.close();
        return data;
    }
    @AfterMethod
    public  void cleanUP(){
        driver.quit();
    }

}
