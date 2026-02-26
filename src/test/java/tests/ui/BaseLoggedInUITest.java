package tests.ui;

import core.driver.DriverManager;
import core.utils.ConfigConstants;
import org.testng.annotations.BeforeMethod;
import pages.InventoryPage;
import pages.LoginPage;

public class BaseLoggedInUITest extends BaseUITest {

    protected InventoryPage inventoryPage;

    @BeforeMethod(alwaysRun = true)
    public void loginSetup() {
        LoginPage loginPage = new LoginPage(DriverManager.getDriver());
        loginPage.loginAs(ConfigConstants.VALID_USERNAME, ConfigConstants.VALID_PASSWORD);

        inventoryPage = new InventoryPage(DriverManager.getDriver());
    }
}