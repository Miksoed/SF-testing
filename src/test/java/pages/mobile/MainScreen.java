package pages.mobile;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebElement;

import java.util.List;

public class MainScreen extends MobileBasePage {
    private static final By SEARCH_TAB = By.xpath("//*[@content-desc='Search' or @text='Search']");
    private static final By SEARCH_CARD = id("search_card");
    /** Кнопки, которыми закрываются экраны первого запуска. */
    private static final By ONBOARDING_BUTTONS = AppiumBy.androidUIAutomator(
            "new UiSelector().descriptionMatches(\"Forward|Close\")");
    private static final By SKIP_BUTTONS = AppiumBy.androidUIAutomator(
            "new UiSelector().textMatches(\"(?i)skip|got it|no thanks|maybe later\")");

    public MainScreen(AndroidDriver driver) {
        super(driver);
    }

    /** Нажимает «дальше/пропустить», пока не появится нижняя навигация. */
    public MainScreen skipOnboarding() {
        wait.ignoring(StaleElementReferenceException.class).until(d -> {
            if (!d.findElements(SEARCH_TAB).isEmpty()) {
                return true;
            }
            for (By button : List.of(SKIP_BUTTONS, ONBOARDING_BUTTONS)) {
                List<WebElement> found = d.findElements(button);
                if (!found.isEmpty()) {
                    found.get(0).click();
                    break;
                }
            }
            return false;
        });
        return this;
    }

    public MainScreen openSearchTab() {
        click(SEARCH_TAB);
        return this;
    }

    public boolean isSearchCardShown() {
        return isShown(SEARCH_CARD);
    }

    public SearchScreen openSearch() {
        openSearchTab();
        click(SEARCH_CARD);
        return new SearchScreen(android);
    }
}
