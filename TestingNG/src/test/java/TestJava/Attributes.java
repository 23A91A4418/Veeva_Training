package TestJava;

import org.testng.annotations.Test;

public class Attributes {
    @Test(invocationCount = 2)
    public void login(){
        System.out.println("Login");
    }
    @Test(description = "Used to add products",priority = 2,dependsOnMethods = "login")
    public void cart(){
        System.out.println("Add to cart");
    }
    @Test(timeOut = 3000,priority = 3,dependsOnMethods = "cart")
    public void payment(){
        System.out.println("Payment");
    }
    @Test(priority = 4)
    public void logout(){
        System.out.println("Logout");
    }
}
