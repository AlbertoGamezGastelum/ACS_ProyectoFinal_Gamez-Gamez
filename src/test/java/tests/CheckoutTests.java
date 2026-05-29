package tests;

import base.Base;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.*;

public class CheckoutTests extends Base {

    @Test
    public void TC013_placeOrderRegisterWhileCheckout() {

        System.out.println("Iniciando TC013 Place Order Register While Checkout");

        HomePage homePage = new HomePage(driver, wait);
        ProductsPage productsPage = new ProductsPage(driver, wait);
        CartPage cartPage = new CartPage(driver, wait);
        SignupLoginPage signupLoginPage = new SignupLoginPage(driver, wait);
        AccountInformationPage accountInfo = new AccountInformationPage(driver, wait);
        AccountCreatedPage accountCreatedPage = new AccountCreatedPage(driver, wait);
        CheckoutPage checkoutPage = new CheckoutPage(driver, wait);
        PaymentPage paymentPage = new PaymentPage(driver, wait);
        DeleteAccountPage deleteAccountPage = new DeleteAccountPage(driver, wait);

        String email = "checkoutuser" + System.currentTimeMillis() + "@mail.com";

        Assert.assertTrue(homePage.isHomePageVisible());

        homePage.clickProducts();
        Assert.assertTrue(productsPage.isAllProductsVisible());

        productsPage.addFirstProductToCart();
        productsPage.clickViewCart();

        Assert.assertTrue(cartPage.isCartVisible());

        cartPage.clickProceedToCheckout();
        cartPage.clickRegisterLogin();

        Assert.assertTrue(signupLoginPage.isNewUserSignupVisible());

        signupLoginPage.enterSignupName("Carlos");
        signupLoginPage.enterSignupEmail(email);
        signupLoginPage.clickSignupButton();

        Assert.assertTrue(accountInfo.isEnterAccountInformationVisible());

        accountInfo.selectTitleMr();
        accountInfo.enterPassword("Password123");
        accountInfo.selectDateOfBirth("1", "January", "2000");
        accountInfo.selectNewsletter();
        accountInfo.selectOffers();

        accountInfo.enterFirstName("Carlos");
        accountInfo.enterLastName("Gamez");
        accountInfo.enterCompany("UABC");
        accountInfo.enterAddress1("Calle 123");
        accountInfo.enterAddress2("Casa 1");
        accountInfo.selectCountry("United States");
        accountInfo.enterState("California");
        accountInfo.enterCity("Los Angeles");
        accountInfo.enterZipcode("12345");
        accountInfo.enterMobileNumber("1234567890");

        accountInfo.clickCreateAccount();

        Assert.assertTrue(accountCreatedPage.isAccountCreatedVisible());

        accountCreatedPage.clickContinue();

        Assert.assertTrue(homePage.isLoggedInVisible());

        homePage.clickCart();

        Assert.assertTrue(cartPage.isCartVisible());

        cartPage.clickProceedToCheckout();

        Assert.assertTrue(checkoutPage.isAddressDetailsVisible());
        Assert.assertTrue(checkoutPage.isReviewOrderVisible());

        checkoutPage.enterComment("Prueba para verificar la orden");
        checkoutPage.clickPlaceOrder();

        paymentPage.enterPaymentDetails(
                "Carlos Gamez",
                "4111111111111111",
                "123",
                "12",
                "2030"
        );

        paymentPage.clickPayAndConfirmOrder();

        boolean result = paymentPage.isOrderPlacedVisible();

        if (result) {
            System.out.println("TC013 PASS");
        } else {
            System.out.println("TC013 FAIL");
        }

        Assert.assertTrue(result);

        homePage.clickDeleteAccount();

        Assert.assertTrue(deleteAccountPage.isAccountDeletedVisible());

        deleteAccountPage.clickContinue();
    }

    @Test
    public void TC014_placeOrderLoginBeforeCheckout() {

        System.out.println("Iniciando TC014 Place Order Login Before Checkout");

        HomePage homePage = new HomePage(driver, wait);
        SignupLoginPage signupLoginPage = new SignupLoginPage(driver, wait);
        ProductsPage productsPage = new ProductsPage(driver, wait);
        CartPage cartPage = new CartPage(driver, wait);
        CheckoutPage checkoutPage = new CheckoutPage(driver, wait);
        PaymentPage paymentPage = new PaymentPage(driver, wait);

        String email = "gamez@test.com";
        String password = "12345";

        Assert.assertTrue(homePage.isHomePageVisible());

        homePage.clickSignupLogin();

        Assert.assertTrue(signupLoginPage.isLoginToAccountVisible());

        signupLoginPage.enterLoginEmail(email);
        signupLoginPage.enterLoginPassword(password);
        signupLoginPage.clickLoginButton();

        Assert.assertTrue(homePage.isLoggedInVisible());

        homePage.clickProducts();

        Assert.assertTrue(productsPage.isAllProductsVisible());

        productsPage.addFirstProductToCart();
        productsPage.clickViewCart();

        Assert.assertTrue(cartPage.isCartVisible());

        cartPage.clickProceedToCheckout();

        Assert.assertTrue(checkoutPage.isAddressDetailsVisible());
        Assert.assertTrue(checkoutPage.isReviewOrderVisible());

        checkoutPage.enterComment("Prueba de orden");
        checkoutPage.clickPlaceOrder();

        paymentPage.enterPaymentDetails(
                "Carlos Gamez",
                "4111111111111111",
                "123",
                "12",
                "2030"
        );

        paymentPage.clickPayAndConfirmOrder();

        boolean result = paymentPage.isOrderPlacedVisible();

        if (result) {
            System.out.println("TC014 PASS");
        } else {
            System.out.println("TC014 FAIL");
        }

        Assert.assertTrue(result);
    }
}