package tests;

import base.Base;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.HomePage;

public class SubscriptionTests extends Base {

    @Test
    public void TC010_verifySubscriptionInHomePage() {

        System.out.println("Iniciando TC010 Verify Subscription In Home Page");

        HomePage homePage = new HomePage(driver, wait);

        boolean homeVisible = homePage.isHomePageVisible();
        Assert.assertTrue(homeVisible);

        boolean subscriptionVisible = homePage.isSubscriptionVisible();
        Assert.assertTrue(subscriptionVisible);

        String email = "alumno" + System.currentTimeMillis() + "@test.com";

        homePage.enterSubscriptionEmail(email);
        homePage.clickSubscriptionButton();

        boolean result = homePage.isSubscriptionSuccessVisible();

        if (result) {
            System.out.println("TC010 PASS");
        } else {
            System.out.println("TC010 FAIL");
        }

        Assert.assertTrue(result);
    }
}