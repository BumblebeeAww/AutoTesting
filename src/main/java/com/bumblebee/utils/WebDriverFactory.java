package com.bumblebee.utils;

import io.github.bonigarcia.wdm.WebDriverManager;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import java.net.URL;
import java.time.Duration;

public class WebDriverFactory {

    // Для ReutersTests
    public static WebDriver createDriver() {
        WebDriverManager.chromedriver().setup();
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--start-maximized");
        options.addArguments("--disable-notifications");
        options.addArguments("--remote-allow-origins=*");
        options.addArguments("--disable-web-security");
        options.addArguments("--user-agent=Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/131.0.0.0 Safari/537.36");
        options.addArguments("--no-sandbox");
        options.addArguments("--disable-dev-shm-usage");
        options.setExperimentalOption("excludeSwitches", new String[]{"enable-automation"});
        options.setExperimentalOption("useAutomationExtension", false);
        WebDriver driver = new ChromeDriver(options);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        return driver;
    }

    // Для Android
    public static AndroidDriver createWikipediaAndroidDriver() throws Exception {
        UiAutomator2Options options = new UiAutomator2Options();
        options.setCapability("appium:platformName", "Android");
        options.setCapability("appium:deviceName", "Android Emulator");
        options.setCapability("appium:automationName", "UiAutomator2");
        options.setCapability("appium:appPackage", "org.wikipedia");
        options.setCapability("appium:appActivity", "org.wikipedia.main.MainActivity");
        options.setCapability("appium:noReset", false);
        options.setCapability("appium:newCommandTimeout", Duration.ofSeconds(300));
        return new AndroidDriver(new URL("http://127.0.0.1:4723"), options);
    }
}