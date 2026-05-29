package tests;

import base.Base;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.HomePage;
import pages.TestCasesPage;

public class TestCasesPageTests extends Base {

    @Test
    public void TC007_verifyTestCasesPage() {

        System.out.println("Iniciando TC007 Verify Test Cases Page");

        HomePage homePage = new HomePage(driver, wait);
        TestCasesPage testCasesPage = new TestCasesPage(driver, wait);

        boolean homeVisible = homePage.isHomePageVisible();
        Assert.assertTrue(homeVisible);

        homePage.clickTestCases();

        boolean result = testCasesPage.isTestCasesPageVisible();

        if (result) {
            System.out.println("TC007 PASS");
        } else {
            System.out.println("TC007 FAIL");
        }

        Assert.assertTrue(result);
    }
}