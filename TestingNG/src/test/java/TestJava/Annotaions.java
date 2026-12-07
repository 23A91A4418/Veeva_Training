package TestJava;

import org.testng.annotations.*;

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
    @BeforeTest
    public void BeforeTest(){
        System.out.println("Before Test");
    }
    @Test
    public void UserLogin(){
        System.out.println("Userlogin");
    }
    @Test
    public void Payment(){
        System.out.println("Payment");
    }
    @AfterTest
    public void AfterTest(){
        System.out.println("After Test");
    }
    @BeforeClass
    public void BeforeClass(){
        System.out.println("Before Class");
    }
    @AfterClass
    public void AfterClass(){
        System.out.println("After Class");
    }

}
