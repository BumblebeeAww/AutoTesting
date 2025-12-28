package com.bumblebee.pages;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class WikipediaAndroidPage {

    private final AndroidDriver driver;
    private final WebDriverWait wait;

    private final By WIKIPEDIA_LOGO = By.id("org.wikipedia:id/main_toolbar_wordmark"); // Логотип

    private final By SEARCH_INPUT = By.id("org.wikipedia:id/search_src_text"); // Поле поиска

    private final By SEARCH_BUTTON = By.id("org.wikipedia:id/search_close_btn"); // Кнопка поиска

    private final By ARTICLE_HEADING = By.id("org.wikipedia:id/view_page_title_text"); // Заголовок статьи

    private final By FIRST_ARTICLE_LINK = By.xpath("(//android.widget.TextView[@resource-id='org.wikipedia:id/page_list_item_title'])[1]"); // Ссылка на первую статью

    private final By MAIN_CONTENT = By.id("org.wikipedia:id/fragment_main_coordinator"); // Главная страница

    private final By BACK_BUTTON = AppiumBy.accessibilityId("Navigate up"); // Кнопка назад

    public WikipediaAndroidPage(AndroidDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    // Проверка на отображение контента главной страницы
    public boolean isMainPageContentDisplayed() {
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(WIKIPEDIA_LOGO));
            return wait.until(ExpectedConditions.visibilityOfElementLocated(MAIN_CONTENT)).isDisplayed();
        } catch (Exception e) {
            System.err.println("Ошибка при загрузке главной страницы Wikipedia: " + e.getMessage());
            return false;
        }
    }

    // Поиск по запросу
    public void searchFor(String query) {
        try {
            WebElement searchInput = wait.until(ExpectedConditions.elementToBeClickable(SEARCH_INPUT));
            searchInput.click();
            searchInput.sendKeys(query);
            wait.until(ExpectedConditions.visibilityOfElementLocated(FIRST_ARTICLE_LINK));
        } catch (Exception e) {
            throw new RuntimeException("Ошибка при поиске: " + e.getMessage());
        }
    }

    // Заголовок статьи
    public String getFirstHeadingText() {
        try {
            WebElement heading = wait.until(ExpectedConditions.visibilityOfElementLocated(ARTICLE_HEADING));
            return heading.getText().trim();
        } catch (Exception e) {
            throw new RuntimeException("Заголовок статьи не найден: " + e.getMessage());
        }
    }

    // Проверка статьи
    public void clickFirstArticleLink() {
        try {
            WebElement articleLink = wait.until(ExpectedConditions.elementToBeClickable(FIRST_ARTICLE_LINK));
            articleLink.click();
            wait.until(ExpectedConditions.visibilityOfElementLocated(ARTICLE_HEADING));
        } catch (Exception e) {
            throw new RuntimeException("Не удалось открыть статью: " + e.getMessage());
        }
    }

    // Проверка поля поиска
    public boolean isSearchInputDisplayedAndEnabled() {
        try {
            WebElement searchInput = wait.until(ExpectedConditions.visibilityOfElementLocated(SEARCH_INPUT));
            return searchInput.isDisplayed() && searchInput.isEnabled();
        } catch (Exception e) {
            System.err.println("Поле поиска не найдено: " + e.getMessage());
            return false;
        }
    }

    // Проверка логотипа
    public boolean isLogoDisplayed() {
        try {
            WebElement logo = wait.until(ExpectedConditions.visibilityOfElementLocated(WIKIPEDIA_LOGO));
            return logo.isDisplayed();
        } catch (Exception e) {
            System.err.println("Логотип не найден: " + e.getMessage());
            return false;
        }
    }

    public void navigateBack() {
        try {
            WebElement backButton = wait.until(ExpectedConditions.elementToBeClickable(BACK_BUTTON));
            backButton.click();
        } catch (Exception e) {
            driver.navigate().back();
        }
    }
}