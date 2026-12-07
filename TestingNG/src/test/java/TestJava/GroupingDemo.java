package TestJava;

import org.testng.annotations.Test;

public class GroupingDemo {
    @Test(groups = "Smoke")
    public void login(){
        System.out.println("Login Sucessful");
    }
    @Test(groups = "Regression")
    public void addToCart(){
        System.out.println("Products added to cart");
    }
    @Test(groups = "Sanity")
    public void search(){
        System.out.println("Search for products");
    }
    @Test(groups = "Regression")
    public void logout(){
        System.out.println("Logout sucessfull");
    }

}
