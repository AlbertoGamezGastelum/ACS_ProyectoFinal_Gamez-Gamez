package pages;

import base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

public class AccountInformationPage extends BasePage {

    private By enterAccountInfoText = By.xpath("//b[contains(text(),'Enter Account Information')]");

    private By titleMr = By.id("id_gender1");
    private By password = By.id("password");

    private By days = By.id("days");
    private By months = By.id("months");
    private By years = By.id("years");

    private By newsletterCheckbox = By.id("newsletter");
    private By offersCheckbox = By.id("optin");

    private By firstName = By.id("first_name");
    private By lastName = By.id("last_name");
    private By company = By.id("company");
    private By address1 = By.id("address1");
    private By address2 = By.id("address2");
    private By country = By.id("country");
    private By state = By.id("state");
    private By city = By.id("city");
    private By zipcode = By.id("zipcode");
    private By mobileNumber = By.id("mobile_number");

    private By createAccountButton = By.xpath("//button[@data-qa='create-account']");

    public AccountInformationPage(WebDriver driver, WebDriverWait wait) {
        super(driver, wait);
    }

    public boolean isEnterAccountInformationVisible() {
        return isVisible(enterAccountInfoText);
    }

    public void selectTitleMr() {
        click(titleMr);
    }

    public void enterPassword(String value) {
        type(password, value);
    }

    public void selectDateOfBirth(String day, String month, String year) {
        selectByValue(days, day);
        selectByVisibleText(months, month);
        selectByValue(years, year);
    }

    public void selectNewsletter() {
        click(newsletterCheckbox);
    }

    public void selectOffers() {
        click(offersCheckbox);
    }

    public void enterFirstName(String value) {
        type(firstName, value);
    }

    public void enterLastName(String value) {
        type(lastName, value);
    }

    public void enterCompany(String value) {
        type(company, value);
    }

    public void enterAddress1(String value) {
        type(address1, value);
    }

    public void enterAddress2(String value) {
        type(address2, value);
    }

    public void selectCountry(String value) {
        selectByVisibleText(country, value);
    }

    public void enterState(String value) {
        type(state, value);
    }

    public void enterCity(String value) {
        type(city, value);
    }

    public void enterZipcode(String value) {
        type(zipcode, value);
    }

    public void enterMobileNumber(String value) {
        type(mobileNumber, value);
    }

    public void clickCreateAccount() {
        click(createAccountButton);
    }
}