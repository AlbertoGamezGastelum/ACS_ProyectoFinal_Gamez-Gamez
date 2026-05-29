package pages;

import base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

public class PaymentPage extends BasePage {

    private By nameOnCard = By.name("name_on_card");
    private By cardNumber = By.name("card_number");
    private By cvc = By.name("cvc");
    private By expiryMonth = By.name("expiry_month");
    private By expiryYear = By.name("expiry_year");
    private By payButton = By.id("submit");
    private By orderPlacedText = By.xpath("//h2[@data-qa='order-placed']");

    public PaymentPage(WebDriver driver, WebDriverWait wait) {
        super(driver, wait);
    }

    public void enterPaymentDetails(String name, String card, String cvcValue, String month, String year) {
        type(nameOnCard, name);
        type(cardNumber, card);
        type(cvc, cvcValue);
        type(expiryMonth, month);
        type(expiryYear, year);
    }

    public void clickPayAndConfirmOrder() {
        click(payButton);
    }

    public boolean isOrderPlacedVisible() {
        return isVisible(orderPlacedText);
    }
}