package pages;

import core.utils.WaitHelper;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class InventoryPage extends BasePage {

    private final By cartBadge = By.className("shopping_cart_badge");
    private final By cartIcon = By.className("shopping_cart_link");
    private final By inventoryList = By.className("inventory_list");

    public InventoryPage(WebDriver driver){
        super(driver);
    }

    private By getProductTitle(String productName) {
        return By.xpath(String.format("//div[@class='inventory_item_name ' and text()='%s']", productName));
    }

    private By getProductDescription(String productName) {
        return By.xpath(String.format("//div[text()='%s']/ancestor::div[@class='inventory_item_description']//div[@class='inventory_item_desc']", productName));
    }

    private By getProductImage(String productName) {
        return By.xpath(String.format("//img[@alt='%s']", productName));
    }

    private By getAddToCartButton(String productName) {
        return By.xpath(String.format("//div[text()='%s']/ancestor::div[@class='inventory_item']//button", productName));
    }

    public boolean isInventoryLoaded() {
        return WaitHelper.waitForVisibility(inventoryList).isDisplayed();
    }

    public boolean isProductTitleVisible(String productName) {
        return WaitHelper.waitForVisibility(getProductTitle(productName)).isDisplayed();
    }

    public boolean isProductDescriptionVisible(String productName) {
        return WaitHelper.waitForVisibility(getProductDescription(productName)).isDisplayed();
    }

    public boolean isProductImageVisible(String productName) {
        return WaitHelper.waitForVisibility(getProductImage(productName)).isDisplayed();
    }

    public void clickAddToCart(String productName) {
        WaitHelper.waitForClickable(getAddToCartButton(productName)).click();
    }

    public String getCartItemsCount() {
        return WaitHelper.waitForVisibility(cartBadge).getText();
    }

    public CartPage goToCart() {
        WaitHelper.waitForClickable(cartIcon).click();
        return new CartPage(driver);
    }
}