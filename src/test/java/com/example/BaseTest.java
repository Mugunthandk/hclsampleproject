
package com.example;

import com.example.utilities.Log;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import org.testng.annotations.BeforeMethod;
import org.testng.annotations.AfterMethod;

import java.time.Duration;

public class BaseTest {

    private static ThreadLocal<WebDriver> driver =
            new ThreadLocal<>();

    @BeforeMethod
    public void setUp() {

        Log.info("Starting Chrome Browser - Thread: "
                + Thread.currentThread().getId());

        try {

            ChromeOptions options = new ChromeOptions();

            // Display Chrome browser on screen
            options.addArguments("--start-maximized");

            WebDriver browser = new ChromeDriver(options);

            driver.set(browser);

            getDriver().manage().timeouts()
                    .implicitlyWait(Duration.ofSeconds(10));

            getDriver().get("https://www.saucedemo.com/");

            Log.info("Website Opened Successfully");

        } catch (Exception e) {

            Log.error("Browser Setup Failed: " + e.getMessage());
            throw e;
        }
    }

    @AfterMethod
    public void tearDown() {

        if (getDriver() != null) {

            try {
                // Keep browser open for 5 seconds for demo
                Thread.sleep(5000);

            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }

            getDriver().quit();

            Log.info("Browser Closed Successfully - Thread: "
                    + Thread.currentThread().getId());

            driver.remove();
        }
    }

    public WebDriver getDriver() {
        return driver.get();
    }
}
