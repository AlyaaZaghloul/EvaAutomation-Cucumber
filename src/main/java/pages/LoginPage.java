package pages;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {
    WebDriver driver;
    By username = By.cssSelector("#user-name");
    By password = By.xpath("//input[@id='password']");
    By loginButton = By.id("login-button");
    public LoginPage(WebDriver driver)
    {
        this.driver = driver;
    }
    public void login(String user, String pass) throws InterruptedException {
        driver.findElement(username).sendKeys(user);
        Thread.sleep(1000);
        driver.findElement(password).sendKeys(pass);
        driver.findElement(loginButton).click();
    }

}
//    By username = By.cssSelector("input[name='username']");
//    By password = By.xpath("//input[@id='password']");
//    By loginButton = By.id("login-button");
//    By AddToCartButton = By.id("add-to-cart-button");
//    By cartIcon = By.cssSelector(".shopping_cart_link");
//    By cartITem = By.cssSelector(".inventory_item_name");
//    // . => class  |  # => id   |