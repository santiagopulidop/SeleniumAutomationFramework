package tests.ui;

import core.driver.DriverManager;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.CartPage;
import core.utils.ConfigConstants;

public class CartTest extends BaseLoggedInUITest {

    private final String TEST_PRODUCT_1 = ConfigConstants.TEST_PRODUCT_1;

    @Test(groups = {"regression"})
    public void testProductAppearsInCartPage() {
        // Case: Validate that the added product is displayed in the cart list
        // Test precondition: We need to add an item to the cart first
        inventoryPage.clickAddToCart(TEST_PRODUCT_1);
        inventoryPage.goToCart();

        CartPage cartPage = new CartPage(DriverManager.getDriver());
        Assert.assertTrue(cartPage.isProductInCart(TEST_PRODUCT_1), "Error: The product did not appear on the cart page.");
    }
}