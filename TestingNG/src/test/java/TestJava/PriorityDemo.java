package TestJava;

import org.testng.annotations.Test;

public class PriorityDemo {
    @Test(priority = 3)
    public void payment(){
        System.out.println("payment Method");
    }
    @Test(priority = 1)
    public void login(){
        System.out.println("Login");
    }
    @Test(priority = 4)
    public void logout(){
        System.out.println("Logout");
    }
    @Test(priority = 2)
    public void addcart(){
        System.out.println("Add to Cart");
    }
}
