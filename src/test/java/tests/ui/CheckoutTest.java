package tests.ui;

import core.driver.DriverManager;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.CartPage;
import pages.CheckoutPage;
import core.utils.ConfigConstants;

@Epic("E-Commerce UI Tests")
@Feature("Checkout Flow")
public class CheckoutTest extends BaseLoggedInUITest {

    @Test(groups = {"e2e","regression"})
    public void testCompleteCheckoutProcess() {
        // Case: Complete E2E flow from adding to cart to finishing the purchase
        inventoryPage.clickAddToCart(ConfigConstants.TEST_PRODUCT_1);
        inventoryPage.goToCart();

        CartPage cartPage = new CartPage(DriverManager.getDriver());
        cartPage.clickCheckout();

        CheckoutPage checkoutPage = new CheckoutPage(DriverManager.getDriver());
        checkoutPage.enterShippingInformation("Camilo", "QA", "050001");
        checkoutPage.clickContinue();
        checkoutPage.clickFinish();

        String successMessage = checkoutPage.getOrderCompleteMessage();
        Assert.assertEquals(successMessage, "Thank you for your order!", "Error: The order confirmation message is not as expected.");
    }
}