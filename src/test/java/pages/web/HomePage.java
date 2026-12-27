package pages.web;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import pages.BasePage;
import utils.Config;

public class HomePage extends BasePage {
    private static final By LOGO = By.cssSelector("img.python-logo");
    private static final By MENU = By.id("mainnav");
    private static final By SEARCH_FIELD = By.id("id-search-field");
    private static final By SEARCH_BUTTON = By.id("submit");

    public HomePage(WebDriver driver) {
        super(driver);
    }

    public HomePage open() {
        driver.get(Config.get("web.url"));
        visible(LOGO);
        return this;
    }

    public boolean isLogoShown() {
        return isShown(LOGO);
    }

    public boolean isMenuShown() {
        return isShown(MENU);
    }

    public boolean isSearchShown() {
        return isShown(SEARCH_FIELD) && isShown(SEARCH_BUTTON);
    }

    public void openSection(String path) {
        click(By.cssSelector("#mainnav > ul > li > a[href='" + path + "']"));
        wait.until(ExpectedConditions.urlContains(path));
    }

    public SearchResultsPage search(String query) {
        type(SEARCH_FIELD, query);
        click(SEARCH_BUTTON);
        wait.until(ExpectedConditions.urlContains("/search/"));
        return new SearchResultsPage(driver);
    }
}
