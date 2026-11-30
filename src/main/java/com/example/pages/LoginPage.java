package com.example.pages;

import com.example.utilities.Log;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.TimeoutException;

import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.Objects;

public class LoginPage {

    private final WebDriver driver;
    private final WebDriverWait wait;

    // Web Elements
    private final By usernameField = By.id("user-name");
    private final By passwordField = By.id("password");
    private final By loginButton = By.id("login-button");
    private final By errorMessage =
            By.cssSelector("h3[data-test='error']");

    // Constructor
    public LoginPage(WebDriver driver) {

        this.driver = Objects.requireNonNull(
            driver,
            "WebDriver cannot be null"
        );

        this.wait = new WebDriverWait(
            driver,
            Duration.ofSeconds(10)
        );

        Log.info("LoginPage initialized successfully");
    }

    // Enter Username
    public void enterUsername(String username) {

        try {

            WebElement element =
                    wait.until(ExpectedConditions.visibilityOfElementLocated(usernameField));

            element.clear();
            element.sendKeys(username);

            Log.info("Username entered successfully");

        } catch (RuntimeException e) {

            Log.error("Username entry failed: " + e.getMessage());
            throw e;
        }
    }

    // Enter Password
    public void enterPassword(String password) {

        try {

            WebElement element =
                    wait.until(ExpectedConditions.visibilityOfElementLocated(passwordField));

            element.clear();
            element.sendKeys(password);

            Log.info("Password entered successfully");

        } catch (RuntimeException e) {

            Log.error("Password entry failed: " + e.getMessage());
            throw e;
        }
    }

    // Click Login
    public void clickLogin() {

        try {

            WebElement element =
                    wait.until(ExpectedConditions.elementToBeClickable(loginButton));

            element.click();

            Log.info("Login button clicked successfully");

        } catch (RuntimeException e) {

            Log.error("Login button click failed: " + e.getMessage());
            throw e;
        }
    }

    // Complete Login Action
    public void login(String username, String password) {

        try {

            Log.info("Login process started");

            enterUsername(username);
            enterPassword(password);
            clickLogin();

            Log.info("Login process completed");

        } catch (RuntimeException e) {

            Log.error("Login process failed: " + e.getMessage());
            throw e;
        }
    }

    // Get Error Message
    public String getErrorMessage() {

        try {

            WebElement element =
                    wait.until(ExpectedConditions.visibilityOfElementLocated(errorMessage));

            String message = element.getText();

            Log.info("Login error message retrieved");

            return message;

        } catch (RuntimeException e) {

            Log.error("Unable to retrieve login error: " + e.getMessage());
            throw e;
        }
    }
}
