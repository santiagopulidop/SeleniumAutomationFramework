package pages;

import core.utils.WaitHelper;
import org.openqa.selenium.By;
import io.qameta.allure.Step;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class LoginPage extends BasePage {

    private final By usernameInput = By.id("user-name");
    private final By passwordInput = By.id("password");
    private final By loginButton = By.id("login-button");
    private final By errorMessage = By.cssSelector("[data-test='error']");

    public LoginPage(WebDriver driver){
        super(driver);
    }

    public void enterUsername(String username) {
        WebElement input = WaitHelper.waitForVisibility(usernameInput);
        input.clear();
        input.sendKeys(username);
    }

    public void enterPassword(String password) {
        WebElement input = WaitHelper.waitForVisibility(passwordInput);
        input.clear();
        input.sendKeys(password);
    }

    public void clickLogin() {
        WebElement button = WaitHelper.waitForClickable(loginButton);
        button.click();
    }

    public InventoryPage loginAs(String username, String password) {
        enterUsername(username);
        enterPassword(password);
        clickLogin();
        return new InventoryPage(driver);
    }

    public String getErrorMessage() {
        WebElement errorMsg = WaitHelper.waitForVisibility(errorMessage);
        return errorMsg.getText();
    }
}