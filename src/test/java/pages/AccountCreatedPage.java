package pages;

import base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

public class AccountCreatedPage extends BasePage {

    private By accountCreatedText = By.xpath("//h2[@data-qa='account-created']");
    private By continueButton = By.xpath("//a[@data-qa='continue-button']");

    public AccountCreatedPage(WebDriver driver, WebDriverWait wait) {
        super(driver, wait);
    }

    public boolean isAccountCreatedVisible() {
        return isVisible(accountCreatedText);
    }

    public void clickContinue() {
        click(continueButton);
    }
}