package pages.mobile;

import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;

import java.util.Map;

public class ArticleScreen extends MobileBasePage {
    private static final By WEB_VIEW = id("page_web_view");
    private static final int MAX_SWIPES = 30;

    public ArticleScreen(AndroidDriver driver) {
        super(driver);
    }

    public String title(String expected) {
        visible(WEB_VIEW);
        return visible(textStartsWith(expected)).getText();
    }

    /** Листает статью вверх, пока не появится элемент с нужным текстом. */
    public boolean scrollTo(String text) {
        visible(WEB_VIEW);
        Dimension size = driver.manage().window().getSize();
        for (int i = 0; i < MAX_SWIPES; i++) {
            if (!driver.findElements(textStartsWith(text)).isEmpty()) {
                return true;
            }
            android.executeScript("mobile: swipeGesture", Map.of(
                    "left", size.width / 4, "top", size.height / 4,
                    "width", size.width / 2, "height", size.height / 2,
                    "direction", "up", "percent", 0.9));
        }
        return false;
    }
}
