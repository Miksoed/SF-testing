package tests.web;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import java.util.List;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;

public class PythonOrgTest extends BaseWebTest {

    @Test(description = "Ключевые элементы главной страницы отображаются")
    public void homePageElementsAreDisplayed() {
        assertTrue(driver.getTitle().contains("Python.org"), "Заголовок: " + driver.getTitle());
        assertTrue(home.isLogoShown(), "Нет логотипа");
        assertTrue(home.isMenuShown(), "Нет главного меню");
        assertTrue(home.isSearchShown(), "Нет формы поиска");
    }

    @DataProvider
    public Object[][] sections() {
        return new Object[][]{
                {"/about/", "About Python"},
                {"/downloads/", "Download Python"},
                {"/doc/", "Documentation"}
        };
    }

    @Test(dataProvider = "sections", description = "Пункт меню открывает нужный раздел")
    public void menuOpensSection(String path, String expectedTitle) {
        home.openSection(path);
        assertTrue(driver.getCurrentUrl().endsWith(path), "URL: " + driver.getCurrentUrl());
        assertTrue(driver.getTitle().contains(expectedTitle), "Заголовок: " + driver.getTitle());
    }

    @DataProvider
    public Object[][] queries() {
        return new Object[][]{{"decorator"}, {"python"}};
    }

    @Test(dataProvider = "queries", description = "Поиск возвращает релевантные результаты")
    public void searchReturnsResults(String query) {
        List<String> results = home.search(query).resultTexts();
        assertTrue(results.stream().anyMatch(r -> r.toLowerCase().contains(query)),
                "Нет результатов по запросу " + query + ": " + results);
    }

    @Test(description = "Форма поиска сообщает об отсутствии результатов")
    public void searchWithoutMatchesShowsMessage() {
        List<String> results = home.search("qzxvkjwq").resultTexts();
        assertEquals(results, List.of("No results found."));
    }
}
