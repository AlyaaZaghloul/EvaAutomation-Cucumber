package Steps;

import base.BaseTest;
import io.cucumber.java.en.*;
import org.testng.Assert;
import pages.AddProducts;
import pages.CartPage;
import pages.LoginPage;

public class AddToCartSteps extends BaseTest {

    LoginPage loginPage;
    AddProducts addProducts;
    CartPage cartPage;

    @Given("User is logged in")
    public void user_is_logged_in() throws InterruptedException {

        setUp();

        loginPage = new LoginPage(driver);
        loginPage.login("standard_user","secret_sauce");
    }

    @When("User adds the backpack to the cart")
    public void user_adds_the_backpack_to_the_cart() {

        addProducts = new AddProducts(driver);
        addProducts.clickAddToCart();
    }

    @And("User opens the cart")
    public void user_opens_the_cart() {

        addProducts.openCart();
    }

    @Then("Product should be displayed in the cart")
    public void product_should_be_displayed_in_the_cart() {

        cartPage = new CartPage(driver);

        Assert.assertEquals(
                cartPage.getProductName(),
                "Sauce Labs Backpack"
        );

        tearDown();
    }
}