package tests.ui;

import core.driver.DriverManager;
import core.utils.ConfigConstants;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.LoginPage;

public class LoginTest extends BaseUITest{

    @Test(groups = {"smoke", "regression"})
    public void testSuccessfulLogin() {
        LoginPage loginPage = new LoginPage(DriverManager.getDriver());

        loginPage.loginAs(ConfigConstants.VALID_USERNAME,ConfigConstants.VALID_PASSWORD);

        String currentURL = DriverManager.getDriver().getCurrentUrl();

        Assert.assertTrue(currentURL.contains("inventory"),
                "Login was not successfull");
    }

    @Test(groups = {"smoke", "regression"})
    public void invalidLogin(){
        LoginPage loginPage = new LoginPage(DriverManager.getDriver());

        loginPage.loginAs("invalid_user","invalid_password");

        String errorText = loginPage.getErrorMessage();

        Assert.assertTrue(errorText.contains("Epic sadface"),
                "Error message was not as expected: "+ errorText);
    }
}
