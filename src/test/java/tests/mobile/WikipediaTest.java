package tests.mobile;

import io.appium.java_client.android.AndroidDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.mobile.ArticleScreen;
import pages.mobile.MainScreen;
import utils.DriverFactory;

import static org.testng.Assert.assertTrue;

public class WikipediaTest {
    private static final String QUERY = "Selenium software";
    private static final String ARTICLE = "Selenium (software)";

    private AndroidDriver driver;
    private MainScreen main;

    @BeforeMethod
    public void setUp() {
        driver = DriverFactory.createAndroidDriver();
        main = new MainScreen(driver).skipOnboarding();
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    @Test(description = "Вкладка поиска отображает строку поиска")
    public void searchBarIsDisplayed() {
        assertTrue(main.openSearchTab().isSearchCardShown());
    }

    @Test(description = "Поиск находит статью по ключевому слову")
    public void searchFindsArticle() {
        assertTrue(main.openSearch().search(QUERY).hasResult(ARTICLE));
    }

    @Test(description = "Открытая статья имеет правильный заголовок")
    public void openedArticleHasExpectedTitle() {
        String title = openArticle().title(ARTICLE);
        assertTrue(title.startsWith(ARTICLE), "Заголовок: " + title);
    }

    @Test(description = "Статью можно прокрутить до раздела References")
    public void articleScrollsToReferences() {
        assertTrue(openArticle().scrollTo("References"), "Раздел References не найден");
    }

    private ArticleScreen openArticle() {
        return main.openSearch().search(QUERY).openResult(ARTICLE);
    }
}
