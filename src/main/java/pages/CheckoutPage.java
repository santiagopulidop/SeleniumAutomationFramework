package pages;

import core.utils.WaitHelper;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CheckoutPage extends BasePage {

    private final By firstNameInput = By.id("first-name");
    private final By lastNameInput = By.id("last-name");
    private final By zipCodeInput = By.id("postal-code");
    private final By continueButton = By.id("continue");
    private final By finishButton = By.id("finish");
    private final By completeHeader = By.className("complete-header");

    public CheckoutPage(WebDriver driver){
        super(driver);
    }

    public void enterShippingInformation(String firstName, String lastName, String zipCode) {
        WaitHelper.waitForVisibility(firstNameInput).sendKeys(firstName);
        WaitHelper.waitForVisibility(lastNameInput).sendKeys(lastName);
        WaitHelper.waitForVisibility(zipCodeInput).sendKeys(zipCode);
    }

    public void clickContinue() {
        WaitHelper.waitForClickable(continueButton).click();
    }

    public void clickFinish() {
        WaitHelper.waitForClickable(finishButton).click();
    }

    public String getOrderCompleteMessage() {
        return WaitHelper.waitForVisibility(completeHeader).getText();
    }
}