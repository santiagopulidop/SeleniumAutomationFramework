package pages;

import core.utils.WaitHelper;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CartPage extends BasePage {

    private final By checkoutButton = By.id("checkout");

    public CartPage(WebDriver driver){
        super(driver);
    }

    private By getCartItemTitle(String productName) {
        return By.xpath(String.format("//div[@class='inventory_item_name' and text()='%s']", productName));
    }

    public boolean isProductInCart(String productName) {
        return WaitHelper.waitForVisibility(getCartItemTitle(productName)).isDisplayed();
    }

    public CheckoutPage clickCheckout() {
        WaitHelper.waitForClickable(checkoutButton).click();
        return new CheckoutPage(driver);
    }
}