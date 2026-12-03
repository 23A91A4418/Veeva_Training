package TestJava;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class demo {
    @Test
    public void Display(){
        System.out.println("TestNG");
    }
    @Test
    public static void main(String[] args){
        demo d=new demo();
        d.Display();
    }

}
