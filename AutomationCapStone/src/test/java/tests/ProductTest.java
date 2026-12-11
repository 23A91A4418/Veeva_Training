
package tests;

import base.BaseTest;
import pages.LoginPage;
import pages.ProductsPage;
import utilities.ExcelReader;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import java.io.IOException;
import java.time.Duration;
import java.util.List;
import listeners.TestListener;
import org.testng.annotations.Listeners;
@Listeners(TestListener.class)
public class ProductTest extends BaseTest {

    @DataProvider(name = "productData")
    public Object[][] getProductData() throws IOException {

        String filePath =
                "src/test/resources/TestData.xlsx";

        return ExcelReader.readExcel(filePath, "Products");
    }

    @Test(dataProvider = "productData")
    public void verifyProducts(String testCaseID,
                               String scenario,
                               String priority,
                               String username,
                               String password,
                               String sortOption,
                               String productName,
                               String expectedResult) {

        LoginPage loginPage = new LoginPage(driver);

        loginPage.login(username, password);

        WebDriverWait wait =
                new WebDriverWait(driver, Duration.ofSeconds(15));

        wait.until(d ->
                d.getCurrentUrl().contains("inventory.html")
        );

        ProductsPage productsPage = new ProductsPage(driver);

        System.out.println("Test Case: " + testCaseID);
        System.out.println("Scenario: " + scenario);


        if (expectedResult.contains("Inventory page is displayed again")) {

            productsPage.openProduct(productName);
            productsPage.backToProducts();

            Assert.assertTrue(
                    driver.getCurrentUrl().contains("inventory.html")
            );

        } else if (expectedResult.contains("Product details open")) {

            productsPage.sortProducts(sortOption);
            productsPage.openProduct(productName);

            Assert.assertEquals(
                    productsPage.getDetailsProductName(),
                    productName
            );

            productsPage.backToProducts();

            Assert.assertTrue(
                    driver.getCurrentUrl().contains("inventory.html")
            );

        } else if (expectedResult.contains("Products appear in ascending name order")) {

            productsPage.sortProducts(sortOption);

            List<String> names = productsPage.getProductNames();

            List<String> sortedNames = new java.util.ArrayList<>(names);
            sortedNames.sort(String.CASE_INSENSITIVE_ORDER);

            Assert.assertEquals(names, sortedNames);

        } else if (expectedResult.contains("Products appear in descending name order")) {

            productsPage.sortProducts(sortOption);

            List<String> names = productsPage.getProductNames();

            List<String> sortedNames = new java.util.ArrayList<>(names);
            sortedNames.sort(String.CASE_INSENSITIVE_ORDER.reversed());

            Assert.assertEquals(names, sortedNames);

        } else if (expectedResult.contains("ascending price order")) {

            productsPage.sortProducts(sortOption);

            List<Double> prices = productsPage.getProductPrices();

            List<Double> sortedPrices = new java.util.ArrayList<>(prices);
            sortedPrices.sort(Double::compareTo);

            Assert.assertEquals(prices, sortedPrices);

        } else if (expectedResult.contains("descending price order")) {

            productsPage.sortProducts(sortOption);

            List<Double> prices = productsPage.getProductPrices();

            List<Double> sortedPrices = new java.util.ArrayList<>(prices);
            sortedPrices.sort(java.util.Collections.reverseOrder());

            Assert.assertEquals(prices, sortedPrices);

        } else if (expectedResult.contains("Six product cards")) {

            Assert.assertEquals(productsPage.getProductCount(), 6);

        } else if (expectedResult.contains("Backpack details page")
                || expectedResult.contains("Bike Light details page")
                || expectedResult.contains("Bolt T-Shirt details page")
                || expectedResult.contains("Fleece Jacket details page")
                || expectedResult.contains("Onesie details page")
                || expectedResult.contains("Selected product details page")) {

            productsPage.openProduct(productName);

            Assert.assertEquals(
                    productsPage.getDetailsProductName(),
                    productName
            );

        } else if (expectedResult.contains("selected product name")) {

            productsPage.openProduct(productName);

            Assert.assertEquals(
                    productsPage.getDetailsProductName(),
                    productName
            );

        } else if (expectedResult.contains("Item total")
                || expectedResult.contains("product price")) {

            String inventoryPrice =
                    productsPage.getProductPriceByName(productName);

            productsPage.openProduct(productName);

            String detailsPrice =
                    productsPage.getDetailsProductPrice();

            Assert.assertEquals(
                    detailsPrice,
                    inventoryPrice,
                    "Product price does not match"
            );

        } else if (expectedResult.contains("description")) {

            Assert.assertTrue(productsPage.areDescriptionsDisplayed());

        } else if (expectedResult.contains("images")) {

            Assert.assertTrue(productsPage.areImagesDisplayed());

        } else if (expectedResult.contains("Add to cart button")) {

            Assert.assertTrue(productsPage.areAddToCartButtonsDisplayed());

        } else if (expectedResult.contains("Cart badge displays 1")) {

            productsPage.addProductToCart(productName);

            Assert.assertEquals(
                    productsPage.getCartBadgeCount(),
                    "1"
            );

        } else if (expectedResult.contains("Inventory page")) {

            Assert.assertTrue(
                    driver.getCurrentUrl().contains("inventory.html")
            );

            Assert.assertEquals(
                    productsPage.getProductCount(),
                    6,
                    "Product list was not displayed correctly"
            );

        } else {

            Assert.fail("No matching validation found for: " + expectedResult);
        }

    }
}
