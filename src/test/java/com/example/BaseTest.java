package com.example;

import com.example.utilities.Log;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import org.testng.annotations.BeforeMethod;
import org.testng.annotations.AfterMethod;

import java.time.Duration;

public class BaseTest {

    private static final ThreadLocal<WebDriver> driver =
            new ThreadLocal<>();

    @BeforeMethod
    public void setUp() {

        Log.info("Starting Chrome Browser - Thread: "
                + Thread.currentThread().getId());

        try {

            ChromeOptions options = new ChromeOptions();
            options.addArguments("--start-maximized");

            WebDriver browser = new ChromeDriver(options);

            driver.set(browser);

            browser.manage().timeouts()
                    .implicitlyWait(Duration.ofSeconds(10));

            browser.get("https://www.saucedemo.com/");

            Log.info("Website Opened Successfully");

        } catch (Exception e) {

            Log.error("Browser Setup Failed: " + e.getMessage());

            WebDriver browser = driver.get();

            if (browser != null) {
                try {
                    browser.quit();
                    Log.info("Partially initialized browser closed");
                } catch (Exception cleanupError) {
                    Log.error("Setup cleanup failed: "
                            + cleanupError.getMessage());
                } finally {
                    driver.remove();
                }
            }

            throw new RuntimeException("Browser setup failed", e);
        }
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {

        WebDriver browser = driver.get();

        try {

            if (browser != null) {

                Log.info("Starting browser cleanup");

                try {
                    Thread.sleep(2000);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    Log.warn("Browser wait interrupted");
                }

                browser.quit();

                Log.info("Browser Closed Successfully - Thread: "
                        + Thread.currentThread().getId());
            }

        } catch (Exception e) {

            Log.error("Browser cleanup failed: " + e.getMessage());

        } finally {

            driver.remove();

            Log.info("WebDriver ThreadLocal removed");
        }
    }

    public WebDriver getDriver() {

        WebDriver browser = driver.get();

        if (browser == null) {
            throw new IllegalStateException(
                    "WebDriver is not initialized. Check browser setup."
            );
        }

        return browser;
    }
}
