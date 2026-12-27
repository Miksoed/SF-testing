package utils;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;

import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;

public final class DriverFactory {
    private DriverFactory() {
    }

    public static WebDriver createWebDriver() {
        boolean headless = Boolean.parseBoolean(Config.get("web.headless"));
        WebDriver driver;
        if ("firefox".equalsIgnoreCase(Config.get("web.browser"))) {
            WebDriverManager.firefoxdriver().setup();
            FirefoxOptions options = new FirefoxOptions();
            if (headless) {
                options.addArguments("-headless");
            }
            driver = new FirefoxDriver(options);
        } else if ("edge".equalsIgnoreCase(Config.get("web.browser"))) {
            EdgeOptions options = new EdgeOptions();
            options.addArguments("--lang=en-US");
            if (headless) {
                options.addArguments("--headless=new");
            }
            driver = new EdgeDriver(options);
        } else {
            WebDriverManager.chromedriver().setup();
            ChromeOptions options = new ChromeOptions();
            options.addArguments("--window-size=1400,1000", "--lang=en-US");
            if (headless) {
                options.addArguments("--headless=new");
            }
            driver = new ChromeDriver(options);
        }
        driver.manage().window().setSize(new org.openqa.selenium.Dimension(1400, 1000));
        return driver;
    }

    public static AndroidDriver createAndroidDriver() {
        UiAutomator2Options options = new UiAutomator2Options()
                .setDeviceName(Config.get("android.device"))
                .setUdid(Config.get("android.device"))
                .setAppPackage("org.wikipedia")
                .setAppActivity("org.wikipedia.main.MainActivity")
                .setAppWaitActivity("*")
                .setLanguage("en")
                .setLocale("US")
                .setNoReset(false) // чистые данные перед каждым тестом
                .setAutoGrantPermissions(true)
                .setNewCommandTimeout(Duration.ofSeconds(120));
        options.setCapability("appium:disableWindowAnimation", true);
        if (!Config.get("apk.path").isEmpty()) {
            options.setApp(Config.get("apk.path"));
        }
        try {
            return new AndroidDriver(new URL(Config.get("appium.url")), options);
        } catch (MalformedURLException e) {
            throw new IllegalArgumentException("Некорректный appium.url", e);
        }
    }
}
