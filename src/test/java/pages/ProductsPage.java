package pages;

import base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ProductsPage extends BasePage {

    private By allProductsTitle = By.xpath("//h2[contains(text(),'All Products')]");
    private By searchInput = By.id("search_product");
    private By searchButton = By.id("submit_search");
    private By searchedProductsTitle = By.xpath("//h2[contains(text(),'Searched Products')]");
    private By firstViewProductBtn = By.xpath("(//a[contains(text(),'View Product')])[1]");
    private By firstAddToCartBtn = By.xpath("(//a[contains(text(),'Add to cart')])[1]");
    private By secondAddToCartBtn = By.xpath("(//a[contains(text(),'Add to cart')])[3]");
    private By continueShoppingBtn = By.xpath("//button[contains(text(),'Continue Shopping')]");
    private By viewCartLink = By.xpath("//u[contains(text(),'View Cart')]");

    public ProductsPage(WebDriver driver, WebDriverWait wait) {
        super(driver, wait);
    }

    public boolean isAllProductsVisible() {
        return isVisible(allProductsTitle);
    }

    public void searchProduct(String productName) {
        type(searchInput, productName);
        click(searchButton);
    }

    public boolean isSearchedProductsVisible() {
        return isVisible(searchedProductsTitle);
    }

    public void clickFirstViewProduct() {
        click(firstViewProductBtn);
    }

    public void addFirstProductToCart() {
        click(firstAddToCartBtn);
    }

    public void addSecondProductToCart() {
        click(secondAddToCartBtn);
    }

    public void clickContinueShopping() {
        click(continueShoppingBtn);
    }

    public void clickViewCart() {
        click(viewCartLink);
    }
}