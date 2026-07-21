package Steps;

import base.BaseTest;
import io.cucumber.java.en.*;
import org.testng.Assert;
import pages.LoginPage;

public class LoginSteps extends BaseTest {

    LoginPage loginPage;

    @Given("User is on Login Page")
    public void user_is_on_login_page() {
        setUp();
        loginPage = new LoginPage(driver);
    }

    @When("User logs in with valid credentials")
    public void user_logs_in_with_valid_credentials() throws InterruptedException {
        loginPage.login("standard_user", "secret_sauce");
    }

    @Then("User should be redirected to Products Page")
    public void user_should_be_redirected_to_products_page() {
        Assert.assertTrue(driver.getCurrentUrl().contains("inventory"));
        tearDown();
    }
}