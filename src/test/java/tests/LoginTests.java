package tests;

import base.Base;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.HomePage;
import pages.SignupLoginPage;

public class LoginTests extends Base {

    @Test
    public void TC002_loginUserWithCorrectEmailAndPassword() {

        System.out.println("Iniciando TC002 Login User With Correct Email And Password");

        HomePage homePage = new HomePage(driver, wait);
        SignupLoginPage signupLoginPage = new SignupLoginPage(driver, wait);

        String email = "gamez@test.com";
        String password = "12345";

        boolean homeVisible = homePage.isHomePageVisible();
        Assert.assertTrue(homeVisible);

        homePage.clickSignupLogin();

        boolean loginVisible = signupLoginPage.isLoginToAccountVisible();
        Assert.assertTrue(loginVisible);

        signupLoginPage.enterLoginEmail(email);
        signupLoginPage.enterLoginPassword(password);
        signupLoginPage.clickLoginButton();

        boolean result = homePage.isLoggedInVisible();

        if (result) {
            System.out.println("TC002 PASS");
        } else {
            System.out.println("TC002 FAIL");
        }

        Assert.assertTrue(result);
    }

    @Test
    public void TC003_loginUserWithIncorrectEmailAndPassword() {

        System.out.println("Iniciando TC003 Login User With Incorrect Email And Password");

        HomePage homePage = new HomePage(driver, wait);
        SignupLoginPage signupLoginPage = new SignupLoginPage(driver, wait);

        String email = "wronguser@test.com";
        String password = "wrongpassword123";

        boolean homeVisible = homePage.isHomePageVisible();
        Assert.assertTrue(homeVisible);

        homePage.clickSignupLogin();

        boolean loginVisible = signupLoginPage.isLoginToAccountVisible();
        Assert.assertTrue(loginVisible);

        signupLoginPage.enterLoginEmail(email);
        signupLoginPage.enterLoginPassword(password);
        signupLoginPage.clickLoginButton();

        boolean result = signupLoginPage.isLoginErrorVisible();

        if (result) {
            System.out.println("TC003 PASS");
        } else {
            System.out.println("TC003 FAIL");
        }

        Assert.assertTrue(result);
    }

    @Test
    public void TC004_logoutUser() {

        System.out.println("Iniciando TC004 Logout User");

        HomePage homePage = new HomePage(driver, wait);
        SignupLoginPage signupLoginPage = new SignupLoginPage(driver, wait);

        String email = "gamez@test.com";
        String password = "12345";

        boolean homeVisible = homePage.isHomePageVisible();
        Assert.assertTrue(homeVisible);

        homePage.clickSignupLogin();

        boolean loginVisible = signupLoginPage.isLoginToAccountVisible();
        Assert.assertTrue(loginVisible);

        signupLoginPage.enterLoginEmail(email);
        signupLoginPage.enterLoginPassword(password);
        signupLoginPage.clickLoginButton();

        boolean loggedIn = homePage.isLoggedInVisible();
        Assert.assertTrue(loggedIn);

        homePage.clickLogout();

        boolean result = signupLoginPage.isLoginToAccountVisible();

        if (result) {
            System.out.println("TC004 PASS");
        } else {
            System.out.println("TC004 FAIL");
        }

        Assert.assertTrue(result);
    }
}