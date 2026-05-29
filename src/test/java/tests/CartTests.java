package tests;

import base.Base;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.CartPage;
import pages.HomePage;
import pages.ProductDetailPage;
import pages.ProductsPage;

public class CartTests extends Base {

    @Test
    public void TC011_addProductsInCart() {

        System.out.println("Iniciando TC011 Add Products In Cart");

        HomePage homePage = new HomePage(driver, wait);
        ProductsPage productsPage = new ProductsPage(driver, wait);
        CartPage cartPage = new CartPage(driver, wait);

        boolean homeVisible = homePage.isHomePageVisible();
        Assert.assertTrue(homeVisible);

        homePage.clickProducts();

        boolean productsVisible = productsPage.isAllProductsVisible();
        Assert.assertTrue(productsVisible);

        productsPage.addFirstProductToCart();
        productsPage.clickContinueShopping();

        productsPage.addSecondProductToCart();
        productsPage.clickViewCart();

        boolean firstProductVisible = cartPage.isFirstProductVisible();
        boolean secondProductVisible = cartPage.isSecondProductVisible();

        boolean result = firstProductVisible && secondProductVisible;

        if (result) {
            System.out.println("TC011 PASS");
        } else {
            System.out.println("TC011 FAIL");
        }

        Assert.assertTrue(result);
    }

    @Test
    public void TC012_verifyProductQuantityInCart() {

        System.out.println("Iniciando TC012 Verify Product Quantity In Cart");

        HomePage homePage = new HomePage(driver, wait);
        ProductsPage productsPage = new ProductsPage(driver, wait);
        ProductDetailPage productDetailPage = new ProductDetailPage(driver, wait);
        CartPage cartPage = new CartPage(driver, wait);

        boolean homeVisible = homePage.isHomePageVisible();
        Assert.assertTrue(homeVisible);

        homePage.clickProducts();

        boolean productsVisible = productsPage.isAllProductsVisible();
        Assert.assertTrue(productsVisible);

        productsPage.clickFirstViewProduct();

        boolean productDetailVisible = productDetailPage.isProductDetailVisible();
        Assert.assertTrue(productDetailVisible);

        productDetailPage.setQuantity("4");
        productDetailPage.clickAddToCart();
        productDetailPage.clickViewCart();

        String quantity = cartPage.getFirstProductQuantity();

        boolean result = quantity.equals("4");

        if (result) {
            System.out.println("TC012 PASS");
        } else {
            System.out.println("TC012 FAIL");
        }

        Assert.assertTrue(result);
    }

    @Test
    public void TC015_removeProductsFromCart() {

        System.out.println("Iniciando TC015 Remove Products From Cart");

        HomePage homePage = new HomePage(driver, wait);
        ProductsPage productsPage = new ProductsPage(driver, wait);
        CartPage cartPage = new CartPage(driver, wait);

        boolean homeVisible = homePage.isHomePageVisible();
        Assert.assertTrue(homeVisible);

        homePage.clickProducts();

        boolean productsVisible = productsPage.isAllProductsVisible();
        Assert.assertTrue(productsVisible);

        productsPage.addFirstProductToCart();
        productsPage.clickViewCart();

        boolean cartVisible = cartPage.isCartVisible();
        Assert.assertTrue(cartVisible);

        cartPage.deleteFirstProduct();

        boolean result = cartPage.isCartEmptyVisible();

        if (result) {
            System.out.println("TC015 PASS");
        } else {
            System.out.println("TC015 FAIL");
        }

        Assert.assertTrue(result);
    }
}