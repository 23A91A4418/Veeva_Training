package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

import java.util.ArrayList;
import java.util.List;

public class ProductsPage {
    WebDriver driver;
    By productList=By.className("inventory_list");
    By productNames=By.className("inventory_item_name");
    By productDescriptions =By.className("inventory_item_desc");
    By productPrices=By.className("inventory_item_price");
    By productImages=By.cssSelector(".inventory_item_img img");
    By sortDropdown=By.className("product_sort_container");
    By cartBadge=By.className("shopping_cart_badge");
    By backToProducts=By.id("back-to-products");
    public ProductsPage(WebDriver driver){
        this.driver=driver;
    }
    public int getProductCount(){
        return driver.findElements(productList).size();
    }
    public List<String> getProductNames(){
        List<String> names=new ArrayList<>();
        for(WebElement element: driver.findElements(productNames)){
            names.add(element.getText());
        }
        return names;
    }
    public List<Double> getProductPrices() {

        List<Double> prices = new ArrayList<>();

        for (WebElement element : driver.findElements(productPrices)) {

            String priceText = element.getText();

            priceText = priceText.replace("$", "");

            prices.add(Double.parseDouble(priceText));
        }

        return prices;
    }
    public void sortProducts(String option){
        Select select=new Select(driver.findElement(sortDropdown));
        select.selectByVisibleText(option);
    }
    public void openProduct(String productName){
        driver.findElement(By.xpath("//div[@class='inventory_item_name' and text()='"
                + productName + "']")).click();
    }
    public String getDetailsProductName() {
        return driver.findElement(
                By.className("inventory_details_name")
        ).getText();
    }

    public String getDetailsProductPrice() {
        return driver.findElement(
                By.className("inventory_details_price")
        ).getText();
    }

    public void backToProducts() {
        driver.findElement(backToProducts).click();
    }

    public boolean areDescriptionsDisplayed() {
        if (driver.findElements(productDescriptions).size() != 6) {
            return false;
        }
        for (WebElement element : driver.findElements(productDescriptions)) {
            if (!element.isDisplayed()) {
                return false;
            }
        }
        return true;
    }

    public boolean areImagesDisplayed() {
        if (driver.findElements(productDescriptions).size() != 6) {
            return false;
        }
        for (WebElement element : driver.findElements(productImages)) {
            if (!element.isDisplayed()) {
                return false;
            }
        }
        return true;
    }

    public boolean areAddToCartButtonsDisplayed() {
        List<WebElement> buttons = driver.findElements(
                By.xpath("//button[contains(@id,'add-to-cart')]")
        );

        for (WebElement button : buttons) {
            if (!button.isDisplayed()) {
                return false;
            }
        }

        return buttons.size() == 6;
    }

    public void addProductToCart(String productName) {
        driver.findElement(By.xpath(
                "//div[@class='inventory_item' and .//div[@class='inventory_item_name' and text()='"
                        + productName + "']]//button"
        )).click();
    }

    public String getCartBadgeCount() {
        return driver.findElement(cartBadge).getText();
    }
    public String getProductPriceByName(String productName) {

        return driver.findElement(By.xpath(
                "//div[@class='inventory_item' and .//div[@class='inventory_item_name' and text()='"
                        + productName
                        + "']]//div[@class='inventory_item_price']"
        )).getText();
    }
}
