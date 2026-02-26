package tests.ui;

import core.driver.DriverManager;
import core.utils.ConfigConstants;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public class BaseUITest {

    @BeforeMethod(alwaysRun = true)
    public void setup() {
        DriverManager.initDriver();
        DriverManager.getDriver().get(ConfigConstants.BASE_URL);
    }

    @AfterMethod(alwaysRun = true)
    public void teardown() {
        DriverManager.quitDriver();
    }
}