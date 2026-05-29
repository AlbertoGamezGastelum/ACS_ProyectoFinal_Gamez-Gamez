package pages;

import base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ProductDetailPage extends BasePage {

    private By productName = By.xpath("//div[contains(@class,'product-information')]/h2");
    private By productCategory = By.xpath("//div[contains(@class,'product-information')]//p[contains(.,'Category')]");
    private By productPrice = By.xpath("//div[contains(@class,'product-information')]//span/span");
    private By productAvailability = By.xpath("//div[contains(@class,'product-information')]//p[contains(.,'Availability')]");
    private By productCondition = By.xpath("//div[contains(@class,'product-information')]//p[contains(.,'Condition')]");
    private By productBrand = By.xpath("//div[contains(@class,'product-information')]//p[contains(.,'Brand')]");
    private By quantityInput = By.id("quantity");
    private By addToCartButton = By.xpath("//button[contains(@class,'cart')]");
    private By viewCartLink = By.xpath("//u[contains(text(),'View Cart')]");

    public ProductDetailPage(WebDriver driver, WebDriverWait wait) {
        super(driver, wait);
    }

    public boolean isProductDetailVisible() {
        return isVisible(productName)
                && isVisible(productCategory)
                && isVisible(productPrice)
                && isVisible(productAvailability)
                && isVisible(productCondition)
                && isVisible(productBrand);
    }

    public void setQuantity(String quantity) {
        clearAndType(quantityInput, quantity);
    }

    public void clickAddToCart() {
        click(addToCartButton);
    }

    public void clickViewCart() {
        click(viewCartLink);
    }
}