package tests.ui;

import core.utils.ConfigConstants;
import org.testng.Assert;
import org.testng.annotations.Test;


public class InventoryTest extends BaseLoggedInUITest {

    private final String TEST_PRODUCT_1 = ConfigConstants.TEST_PRODUCT_1;
    private final String TEST_PRODUCT_2 = ConfigConstants.TEST_PRODUCT_2;

    @Test
    public void testProductCardDetails() {
        // Case: Validate that the product card has a title, description, and image visible
        Assert.assertTrue(inventoryPage.isProductTitleVisible(TEST_PRODUCT_1), "Error: Product title is missing.");
        Assert.assertTrue(inventoryPage.isProductDescriptionVisible(TEST_PRODUCT_1), "Error: Product description is missing.");
        Assert.assertTrue(inventoryPage.isProductImageVisible(TEST_PRODUCT_1), "Error: Product image is missing.");
    }

    @Test(groups = {"regression"})
    public void testAddSingleProductToCart() {
        // Case: Add a single product and validate the cart badge counter
        inventoryPage.clickAddToCart(TEST_PRODUCT_1);
        Assert.assertEquals(inventoryPage.getCartItemsCount(), "1", "Error: Cart badge count did not update to 1.");
    }

    @Test(groups = {"regression"})
    public void testAddMultipleProductsToCart() {
        // Case: Add multiple products and validate that the badge counts correctly
        inventoryPage.clickAddToCart(TEST_PRODUCT_1);
        inventoryPage.clickAddToCart(TEST_PRODUCT_2);
        Assert.assertEquals(inventoryPage.getCartItemsCount(), "2", "Error: Cart badge count did not update to 2.");
    }
}