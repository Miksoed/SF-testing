package pages.mobile;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;

public class SearchScreen extends MobileBasePage {
    private static final By INPUT = id("search_src_text");

    public SearchScreen(AndroidDriver driver) {
        super(driver);
    }

    public SearchScreen search(String query) {
        type(INPUT, query);
        return this;
    }

    /** Результат ищется по тексту: список свёрстан на Compose и не имеет resource-id. */
    private static By result(String title) {
        return AppiumBy.androidUIAutomator(
                "new UiSelector().className(\"android.widget.TextView\").text(\"" + title + "\")");
    }

    public boolean hasResult(String title) {
        return isShown(result(title));
    }

    public ArticleScreen openResult(String title) {
        click(result(title));
        return new ArticleScreen(android);
    }
}
