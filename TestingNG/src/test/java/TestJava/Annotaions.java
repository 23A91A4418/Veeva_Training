package TestJava;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class Annotaions {
    @BeforeMethod
    public void BeforeMethod(){
        System.out.println("OpenBrowser");
    }
    @Test
    public void login(){
        System.out.println("Login");
    }
    @Test
    public void search(){
        System.out.println("Search for Products");
    }
    @AfterMethod
    public void logout(){
        System.out.println("Logout");
    }
}
