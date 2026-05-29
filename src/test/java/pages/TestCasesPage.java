package pages;

import base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

public class TestCasesPage extends BasePage {

    private By testCasesTitle = By.xpath("//b[contains(text(),'Test Cases')]");

    public TestCasesPage(WebDriver driver, WebDriverWait wait) {
        super(driver, wait);
    }

    public boolean isTestCasesPageVisible() {
        return isVisible(testCasesTitle);
    }
}