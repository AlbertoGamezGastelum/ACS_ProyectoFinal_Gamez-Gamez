package pages;

import base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ContactUsPage extends BasePage {

    private By getInTouchText = By.xpath("//h2[contains(text(),'Get In Touch')]");
    private By nameInput = By.name("name");
    private By emailInput = By.name("email");
    private By subjectInput = By.name("subject");
    private By messageInput = By.id("message");
    private By submitButton = By.name("submit");
    private By successMessage = By.xpath("//div[contains(@class,'status') and contains(text(),'Success')]");
    private By homeButton = By.xpath("//a[contains(@class,'btn-success')]");

    public ContactUsPage(WebDriver driver, WebDriverWait wait) {
        super(driver, wait);
    }

    public boolean isGetInTouchVisible() {
        return isVisible(getInTouchText);
    }

    public void enterName(String value) {
        type(nameInput, value);
    }

    public void enterEmail(String value) {
        type(emailInput, value);
    }

    public void enterSubject(String value) {
        type(subjectInput, value);
    }

    public void enterMessage(String value) {
        type(messageInput, value);
    }

    public void clickSubmit() {
        click(submitButton);
    }

    public boolean isSuccessMessageVisible() {
        return isVisible(successMessage);
    }

    public void clickHomeButton() {
        click(homeButton);
    }
}