package pages;

import base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

public class CartPage extends BasePage {

    private By cartTable = By.id("cart_info");
    private By proceedToCheckoutBtn = By.xpath("//a[contains(text(),'Proceed To Checkout')]");
    private By registerLoginLink = By.xpath("//u[contains(text(),'Register / Login')]");
    private By firstDeleteProductBtn = By.xpath("(//a[contains(@class,'cart_quantity_delete')])[1]");
    private By cartEmptyText = By.xpath("//*[contains(text(),'Cart is empty')]");
    private By firstQuantity = By.xpath("(//td[@class='cart_quantity']/button)[1]");
    private By firstProduct = By.xpath("(//td[@class='cart_description'])[1]");
    private By secondProduct = By.xpath("(//td[@class='cart_description'])[2]");

    public CartPage(WebDriver driver, WebDriverWait wait) {
        super(driver, wait);
    }

    public boolean isCartVisible() {
        return isVisible(cartTable);
    }

    public boolean isFirstProductVisible() {
        return isVisible(firstProduct);
    }

    public boolean isSecondProductVisible() {
        return isVisible(secondProduct);
    }

    public void clickProceedToCheckout() {
        click(proceedToCheckoutBtn);
    }

    public void clickRegisterLogin() {
        click(registerLoginLink);
    }

    public void deleteFirstProduct() {
        click(firstDeleteProductBtn);
    }

    public boolean isCartEmptyVisible() {
        return isVisible(cartEmptyText);
    }

    public String getFirstProductQuantity() {
        return getText(firstQuantity);
    }
}