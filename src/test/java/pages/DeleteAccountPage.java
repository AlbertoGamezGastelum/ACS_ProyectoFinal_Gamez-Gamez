package pages;

import base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

public class DeleteAccountPage extends BasePage {

    private By accountDeletedText = By.xpath("//h2[@data-qa='account-deleted']");
    private By continueButton = By.xpath("//a[@data-qa='continue-button']");

    public DeleteAccountPage(WebDriver driver, WebDriverWait wait) {
        super(driver, wait);
    }

    public boolean isAccountDeletedVisible() {
        return isVisible(accountDeletedText);
    }

    public void clickContinue() {
        click(continueButton);
    }
}