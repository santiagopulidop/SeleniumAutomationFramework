package pages;

import core.driver.DriverManager;
import org.openqa.selenium.WebDriver;

public abstract class BasePage {

    protected WebDriver driver;

    public BasePage(WebDriver driver){
        this.driver = driver;
    }

    protected void navigateTo(String url) {
        DriverManager.getDriver().get(url);
    }

    protected String getCurrentUrl() {
        return DriverManager.getDriver().getCurrentUrl();
    }

    protected String getPageTitle() {
        return DriverManager.getDriver().getTitle();
    }
}