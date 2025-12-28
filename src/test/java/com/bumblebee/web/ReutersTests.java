package com.bumblebee.web;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import com.bumblebee.utils.WebDriverFactory;
import com.bumblebee.pages.ReutersPage;

public class ReutersTests {

    private WebDriver driver;
    private ReutersPage reutersPage;

    @BeforeMethod
    public void setUp() {
        driver = WebDriverFactory.createDriver();
        reutersPage = new ReutersPage(driver);
    }

    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    @Test
    public void testPageLoad() {
        Assert.assertTrue(reutersPage.isMainPageContentDisplayed(), "Main page content should be displayed");
    }

    @Test
    public void testSearchFunctionality() {
        reutersPage.searchFor("technology");
        Assert.assertTrue(driver.getCurrentUrl().contains("/search/"), "URL should contain '/search/' after search");
        // Дополнительно: проверить заголовок первой статьи
        String heading = reutersPage.getFirstHeadingText();
        Assert.assertFalse(heading.isEmpty(), "Heading should not be empty");
    }

    @Test
    public void testNavigation() {
        driver.get("https://www.reuters.com/world/");
        Assert.assertTrue(driver.getCurrentUrl().contains("/world/"), "URL should contain '/world/' after navigation");
    }

    @Test
    public void testRandomPageNavigation() {
        reutersPage.clickRandomPageLink();
        Assert.assertTrue(driver.getCurrentUrl().contains("/article/"), "URL should contain '/article/' after clicking article");
        String heading = reutersPage.getFirstHeadingText();
        Assert.assertFalse(heading.isEmpty(), "Article heading should not be empty");
    }

    @Test
    public void testSearchInputDisplayed() {
        Assert.assertTrue(reutersPage.isSearchInputDisplayedAndEnabled(), "Search input should be displayed and enabled");
    }

    @Test
    public void testLogoDisplayed() {
        Assert.assertTrue(reutersPage.isLogoDisplayed(), "Logo should be displayed");
    }
}