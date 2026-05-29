package tests;

import base.Base;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.ContactUsPage;
import pages.HomePage;

public class ContactUsTests extends Base {

    @Test
    public void TC006_contactUsForm() {

        System.out.println("Iniciando TC006 Contact Us Form");

        HomePage homePage = new HomePage(driver, wait);
        ContactUsPage contactUsPage = new ContactUsPage(driver, wait);

        boolean homeVisible = homePage.isHomePageVisible();
        Assert.assertTrue(homeVisible);

        homePage.clickContactUs();

        boolean contactPageVisible = contactUsPage.isGetInTouchVisible();
        Assert.assertTrue(contactPageVisible);

        contactUsPage.enterName("Carlos Gamez");
        contactUsPage.enterEmail("carlos@test.com");
        contactUsPage.enterSubject("Proyecto final");
        contactUsPage.enterMessage(
                "Queremos excentar la materia de Aseguramiento de la Calidad de Software"
        );

        contactUsPage.clickSubmit();

        driver.switchTo().alert().accept();

        boolean result = contactUsPage.isSuccessMessageVisible();

        if (result) {
            System.out.println("TC006 PASS");
        } else {
            System.out.println("TC006 FAIL");
        }

        Assert.assertTrue(result);

        contactUsPage.clickHomeButton();

        Assert.assertTrue(homePage.isHomePageVisible());
    }
}