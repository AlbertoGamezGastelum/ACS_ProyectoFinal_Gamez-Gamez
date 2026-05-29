package pages;

import base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

public class HomePage extends BasePage {

    private By signupLoginBtn = By.xpath("//a[contains(text(),'Signup / Login')]");
    private By loggedInText = By.xpath("//a[contains(text(),'Logged in as')]");
    private By deleteAccountBtn = By.xpath("//a[contains(text(),'Delete Account')]");
    private By logoutBtn = By.xpath("//a[contains(text(),'Logout')]");
    private By productsBtn = By.xpath("//a[contains(text(),'Products')]");
    private By cartBtn = By.xpath("//a[contains(text(),'Cart')]");
    private By contactUsBtn = By.xpath("//a[contains(text(),'Contact us')]");
    private By testCasesBtn = By.xpath("//a[contains(text(),'Test Cases')]");
    private By subscriptionTitle = By.xpath("//h2[contains(text(),'Subscription')]");
    private By subscriptionEmail = By.id("susbscribe_email");
    private By subscriptionButton = By.id("subscribe");
    private By subscriptionSuccess = By.xpath("//div[contains(text(),'You have been successfully subscribed!')]");

    public HomePage(WebDriver driver, WebDriverWait wait) {
        super(driver, wait);
    }

    public boolean isHomePageVisible() {
        return isVisible(signupLoginBtn);
    }

    public void clickSignupLogin() {
        click(signupLoginBtn);
    }

    public boolean isLoggedInVisible() {
        return isVisible(loggedInText);
    }

    public void clickDeleteAccount() {
        click(deleteAccountBtn);
    }

    public void clickLogout() {
        click(logoutBtn);
    }

    public void clickProducts() {
        click(productsBtn);
    }

    public void clickCart() {
        click(cartBtn);
    }

    public void clickContactUs() {
        click(contactUsBtn);
    }

    public void clickTestCases() {
        click(testCasesBtn);
    }

    public boolean isSubscriptionVisible() {
        return isVisible(subscriptionTitle);
    }

    public void enterSubscriptionEmail(String email) {
        type(subscriptionEmail, email);
    }

    public void clickSubscriptionButton() {
        click(subscriptionButton);
    }

    public boolean isSubscriptionSuccessVisible() {
        return isVisible(subscriptionSuccess);
    }
}