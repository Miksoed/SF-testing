package tests.web;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import pages.web.HomePage;
import utils.DriverFactory;

public abstract class BaseWebTest {
    protected WebDriver driver;
    protected HomePage home;

    @BeforeMethod
    public void setUp() {
        driver = DriverFactory.createWebDriver();
        home = new HomePage(driver).open();
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
