package pages;

import base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

public class SignupLoginPage extends BasePage {

    private By signupName = By.name("name");
    private By signupEmail = By.xpath("//input[@data-qa='signup-email']");
    private By signupButton = By.xpath("//button[@data-qa='signup-button']");

    private By loginEmail = By.xpath("//input[@data-qa='login-email']");
    private By loginPassword = By.xpath("//input[@data-qa='login-password']");
    private By loginButton = By.xpath("//button[@data-qa='login-button']");

    private By newUserSignupText = By.xpath("//h2[contains(text(),'New User Signup!')]");
    private By loginToAccountText = By.xpath("//h2[contains(text(),'Login to your account')]");
    private By loginError = By.xpath("//p[contains(text(),'Your email or password is incorrect!')]");
    private By emailAlreadyExistsError = By.xpath("//p[contains(text(),'Email Address already exist!')]");

    public SignupLoginPage(WebDriver driver, WebDriverWait wait) {
        super(driver, wait);
    }

    public boolean isNewUserSignupVisible() {
        return isVisible(newUserSignupText);
    }

    public boolean isLoginToAccountVisible() {
        return isVisible(loginToAccountText);
    }

    public void enterSignupName(String name) {
        type(signupName, name);
    }

    public void enterSignupEmail(String email) {
        type(signupEmail, email);
    }

    public void clickSignupButton() {
        click(signupButton);
    }

    public void enterLoginEmail(String email) {
        type(loginEmail, email);
    }

    public void enterLoginPassword(String password) {
        type(loginPassword, password);
    }

    public void clickLoginButton() {
        click(loginButton);
    }

    public boolean isLoginErrorVisible() {
        return isVisible(loginError);
    }

    public boolean isEmailAlreadyExistsVisible() {
        return isVisible(emailAlreadyExistsError);
    }
}