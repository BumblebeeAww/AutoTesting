package com.bumblebee.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class ReutersPage {

    private final WebDriver driver;
    private final WebDriverWait wait;
    private static final String BASE_URL = "https://www.reuters.com";

    // Локатор для логотипа Reuters
    private final By REUTERS_LOGO = By.xpath("//img[@alt='Reuters']");

    // Локатор для поля поиска
    private final By SEARCH_INPUT = By.xpath("//input[@type='search']");

    // Локатор для кнопки поиска
    private final By SEARCH_BUTTON = By.xpath("//button[contains(@class, 'search-submit') or @type='submit']");

    // Локатор для заголовка статьи
    private final By ARTICLE_HEADING = By.xpath("//h1[contains(@class, 'article-header__title') or @data-testid='Headline']");

    // Локатор для ссылки на первую статью
    private final By RANDOM_ARTICLE_LINK = By.xpath("//a[contains(@href, '/article/')][1]");

    // Локатор для главной страницы
    private final By MAIN_CONTENT = By.xpath("//main");

    public ReutersPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    public boolean isMainPageContentDisplayed() {
        try {
            driver.get(BASE_URL);
            wait.until(ExpectedConditions.urlToBe(BASE_URL + "/"));
            wait.until(ExpectedConditions.visibilityOfElementLocated(REUTERS_LOGO));
            return wait.until(ExpectedConditions.visibilityOfElementLocated(MAIN_CONTENT)).isDisplayed();
        } catch (Exception e) {
            System.err.println("Ошибка при загрузке главной страницы: " + e.getMessage());
            return false;
        }
    }

    //Поиск по запросу
    public void searchFor(String query) {
        try {
            WebElement searchInput = wait.until(ExpectedConditions.visibilityOfElementLocated(SEARCH_INPUT));
            searchInput.clear();
            searchInput.sendKeys(query);

            // Клик кнопки поиска
            try {
                WebElement searchButton = wait.until(ExpectedConditions.elementToBeClickable(SEARCH_BUTTON));
                searchButton.click();
            } catch (Exception e) {
                searchInput.submit();
            }

            // Загрузка результатов
            wait.until(ExpectedConditions.urlContains("/search/"));
        } catch (Exception e) {
            throw new RuntimeException("Ошибка при выполнении поиска: " + e.getMessage());
        }
    }

    public String getFirstHeadingText() {
        try {
            WebElement heading = wait.until(ExpectedConditions.visibilityOfElementLocated(ARTICLE_HEADING));
            return heading.getText().trim();
        } catch (Exception e) {
            throw new RuntimeException("Заголовок статьи не найден: " + e.getMessage());
        }
    }

    // Клик первой страницы
    public void clickRandomPageLink() {
        try {
            WebElement randomLink = wait.until(ExpectedConditions.elementToBeClickable(RANDOM_ARTICLE_LINK));
            randomLink.click();
            wait.until(ExpectedConditions.visibilityOfElementLocated(ARTICLE_HEADING));
        } catch (Exception e) {
            throw new RuntimeException("Не удалось кликнуть на статью: " + e.getMessage());
        }
    }

    public boolean isSearchInputDisplayedAndEnabled() {
        try {
            WebElement searchInput = wait.until(ExpectedConditions.visibilityOfElementLocated(SEARCH_INPUT));
            return searchInput.isDisplayed() && searchInput.isEnabled();
        } catch (Exception e) {
            System.err.println("Поле поиска не найдено: " + e.getMessage());
            return false;
        }
    }

    // Логотип Reuters
    public boolean isLogoDisplayed() {
        try {
            WebElement logo = wait.until(ExpectedConditions.visibilityOfElementLocated(REUTERS_LOGO));
            return logo.isDisplayed();
        } catch (Exception e) {
            System.err.println("Логотип не найден: " + e.getMessage());
            return false;
        }
    }
}