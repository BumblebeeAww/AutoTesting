package com.bumblebee.mobile;

import io.appium.java_client.android.AndroidDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import com.bumblebee.utils.WebDriverFactory;
import com.bumblebee.pages.WikipediaAndroidPage;

public class WikipediaAndroidTests {

    private AndroidDriver driver;
    private WikipediaAndroidPage wikiPage;

    @BeforeMethod
    public void setUp() throws Exception {
        driver = WebDriverFactory.createWikipediaAndroidDriver();
        wikiPage = new WikipediaAndroidPage(driver);
    }

    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    @Test
    public void testPageLoad() {
        Assert.assertTrue(wikiPage.isMainPageContentDisplayed(), "Main page content should be displayed");
    }

    @Test
    public void testSearchFunctionality() {
        wikiPage.searchFor("Java programming");
        wikiPage.clickFirstArticleLink();
        String heading = wikiPage.getFirstHeadingText();
        Assert.assertTrue(heading.toLowerCase().contains("java"), "Heading should contain 'java'");
    }

    @Test
    public void testInputField() {
        wikiPage.searchFor("Test input");
        Assert.assertTrue(wikiPage.isSearchInputDisplayedAndEnabled(), "Search input should be displayed and enabled");
    }

    @Test
    public void testLogoDisplayed() {
        Assert.assertTrue(wikiPage.isLogoDisplayed(), "Logo should be displayed");
    }

    @Test
    public void testNavigationBack() {
        wikiPage.searchFor("Test");
        wikiPage.clickFirstArticleLink();
        wikiPage.navigateBack();
        Assert.assertTrue(wikiPage.isMainPageContentDisplayed(), "Should return to main page after back");
    }
}