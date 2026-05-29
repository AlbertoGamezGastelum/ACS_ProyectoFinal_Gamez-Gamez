package tests;

import base.Base;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.HomePage;
import pages.ProductDetailPage;
import pages.ProductsPage;

public class ProductsTests extends Base {

    @Test
    public void TC008_verifyAllProductsAndProductDetailPage() {

        System.out.println("Iniciando TC008 Verify All Products And Product Detail Page");

        HomePage homePage = new HomePage(driver, wait);
        ProductsPage productsPage = new ProductsPage(driver, wait);
        ProductDetailPage productDetailPage = new ProductDetailPage(driver, wait);

        boolean homeVisible = homePage.isHomePageVisible();
        Assert.assertTrue(homeVisible);

        homePage.clickProducts();

        boolean allProductsVisible = productsPage.isAllProductsVisible();
        Assert.assertTrue(allProductsVisible);

        productsPage.clickFirstViewProduct();

        boolean result = productDetailPage.isProductDetailVisible();

        if (result) {
            System.out.println("TC008 PASS");
        } else {
            System.out.println("TC008 FAIL");
        }

        Assert.assertTrue(result);
    }

    @Test
    public void TC009_searchProduct() {

        System.out.println("Iniciando TC009 Search Product");

        HomePage homePage = new HomePage(driver, wait);
        ProductsPage productsPage = new ProductsPage(driver, wait);

        boolean homeVisible = homePage.isHomePageVisible();
        Assert.assertTrue(homeVisible);

        homePage.clickProducts();

        boolean allProductsVisible = productsPage.isAllProductsVisible();
        Assert.assertTrue(allProductsVisible);

        productsPage.searchProduct("Blue Top");

        boolean result = productsPage.isSearchedProductsVisible();

        if (result) {
            System.out.println("TC009 PASS");
        } else {
            System.out.println("TC009 FAIL");
        }

        Assert.assertTrue(result);
    }
}