package tests;
import base.BaseTest;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.CartPage;
import pages.AddProducts;
import pages.LoginPage;

public class AddToCartTest extends BaseTest {

    @Test
    public void addProductToCart() throws InterruptedException {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("standard_user", "secret_sauce");
        AddProducts inventoryPage = new AddProducts(driver);
        inventoryPage.clickAddToCart();
        inventoryPage.openCart();
        CartPage cartPage = new CartPage(driver);

        Assert.assertEquals(
                cartPage.getProductName(),
                "Sauce Labs Backpack"
        );
        Assert.assertEquals(
                driver.getTitle(),
                "Swag Labs"
        );

    }
}
