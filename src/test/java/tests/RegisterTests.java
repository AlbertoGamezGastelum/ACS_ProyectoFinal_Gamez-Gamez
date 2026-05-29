package tests;

import base.Base;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.AccountCreatedPage;
import pages.AccountInformationPage;
import pages.DeleteAccountPage;
import pages.HomePage;
import pages.SignupLoginPage;

public class RegisterTests extends Base {

    @Test
    public void TC001_registerUser() {

        System.out.println("Iniciando TC001 Register User");

        HomePage homePage = new HomePage(driver, wait);
        SignupLoginPage signupLoginPage = new SignupLoginPage(driver, wait);
        AccountInformationPage accountInfo = new AccountInformationPage(driver, wait);
        AccountCreatedPage accountCreatedPage = new AccountCreatedPage(driver, wait);
        DeleteAccountPage deleteAccountPage = new DeleteAccountPage(driver, wait);

        String email = "testuser" + System.currentTimeMillis() + "@mail.com";

        boolean homeVisible = homePage.isHomePageVisible();
        Assert.assertTrue(homeVisible);

        homePage.clickSignupLogin();

        boolean signupVisible = signupLoginPage.isNewUserSignupVisible();
        Assert.assertTrue(signupVisible);

        signupLoginPage.enterSignupName("Alberto");
        signupLoginPage.enterSignupEmail(email);
        signupLoginPage.clickSignupButton();

        boolean accountInfoVisible = accountInfo.isEnterAccountInformationVisible();
        Assert.assertTrue(accountInfoVisible);

        accountInfo.selectTitleMr();
        accountInfo.enterPassword("Password123");
        accountInfo.selectDateOfBirth("1", "January", "2000");
        accountInfo.selectNewsletter();
        accountInfo.selectOffers();

        accountInfo.enterFirstName("Alberto");
        accountInfo.enterLastName("Gamez");
        accountInfo.enterCompany("UABC");
        accountInfo.enterAddress1("Street 123");
        accountInfo.enterAddress2("Apartment 1");
        accountInfo.selectCountry("United States");
        accountInfo.enterState("California");
        accountInfo.enterCity("Los Angeles");
        accountInfo.enterZipcode("12345");
        accountInfo.enterMobileNumber("1234567890");

        accountInfo.clickCreateAccount();

        boolean result = accountCreatedPage.isAccountCreatedVisible();

        if (result) {
            System.out.println("TC001 PASS");
        } else {
            System.out.println("TC001 FAIL");
        }

        Assert.assertTrue(result);

        accountCreatedPage.clickContinue();

        boolean loggedIn = homePage.isLoggedInVisible();
        Assert.assertTrue(loggedIn);

        homePage.clickDeleteAccount();

        boolean deleted = deleteAccountPage.isAccountDeletedVisible();
        Assert.assertTrue(deleted);

        deleteAccountPage.clickContinue();
    }

    @Test
    public void TC005_registerUserWithExistingEmail() {

        System.out.println("Iniciando TC005 Register User With Existing Email");

        HomePage homePage = new HomePage(driver, wait);
        SignupLoginPage signupLoginPage = new SignupLoginPage(driver, wait);

        String existingEmail = "test@test.com";

        boolean homeVisible = homePage.isHomePageVisible();
        Assert.assertTrue(homeVisible);

        homePage.clickSignupLogin();

        boolean signupVisible = signupLoginPage.isNewUserSignupVisible();
        Assert.assertTrue(signupVisible);

        signupLoginPage.enterSignupName("Alberto");
        signupLoginPage.enterSignupEmail(existingEmail);
        signupLoginPage.clickSignupButton();

        boolean result = signupLoginPage.isEmailAlreadyExistsVisible();

        if (result) {
            System.out.println("TC005 PASS");
        } else {
            System.out.println("TC005 FAIL");
        }

        Assert.assertTrue(result);
    }
}