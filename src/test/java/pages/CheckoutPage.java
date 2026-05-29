package pages;

import base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

public class CheckoutPage extends BasePage {

    private By addressDetailsTitle = By.xpath("//h2[contains(text(),'Address Details')]");
    private By reviewOrderTitle = By.xpath("//h2[contains(text(),'Review Your Order')]");
    private By commentTextArea = By.name("message");
    private By placeOrderButton = By.xpath("//a[contains(text(),'Place Order')]");

    public CheckoutPage(WebDriver driver, WebDriverWait wait) {
        super(driver, wait);
    }

    public boolean isAddressDetailsVisible() {
        return isVisible(addressDetailsTitle);
    }

    public boolean isReviewOrderVisible() {
        return isVisible(reviewOrderTitle);
    }

    public void enterComment(String comment) {
        type(commentTextArea, comment);
    }

    public void clickPlaceOrder() {
        click(placeOrderButton);
    }
}