package pages.web;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import pages.BasePage;

import java.util.List;
import java.util.stream.Collectors;

public class SearchResultsPage extends BasePage {
    private static final By ITEMS = By.cssSelector("ul.list-recent-events li");

    public SearchResultsPage(WebDriver driver) {
        super(driver);
    }

    public List<String> resultTexts() {
        return wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(ITEMS)).stream()
                .map(WebElement::getText)
                .collect(Collectors.toList());
    }
}
