package pages.mobile;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import pages.BasePage;

public abstract class MobileBasePage extends BasePage {
    protected final AndroidDriver android;

    protected MobileBasePage(AndroidDriver driver) {
        super(driver);
        this.android = driver;
    }

    protected static By id(String name) {
        return AppiumBy.id("org.wikipedia:id/" + name);
    }

    protected static By textStartsWith(String text) {
        return AppiumBy.androidUIAutomator("new UiSelector().textStartsWith(\"" + text + "\")");
    }
}
