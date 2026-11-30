package com.example.tests;

import com.example.BaseTest;
import com.example.pages.LoginPage;
import com.example.utilities.Log;

import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginTest extends BaseTest {

    // 1. Valid login
    @Test
    public void verifySuccessfulLogin() {

        Log.info("Starting valid login test");

        LoginPage loginPage = new LoginPage(getDriver());
        loginPage.login("standard_user", "secret_sauce");

        String currentUrl = getDriver().getCurrentUrl();

        Assert.assertTrue(
            currentUrl.contains("inventory.html"),
            "Login failed!"
        );

        Log.info("PASS: Valid login verified");
    }

    // 2. Invalid login
    @Test
    public void verifyInvalidLogin() {

        Log.info("Starting invalid login test");

        LoginPage loginPage = new LoginPage(getDriver());
        loginPage.login("invalid_user", "wrong_password");

        String error = loginPage.getErrorMessage();

        Assert.assertTrue(
            error.contains("Username and password do not match"),
            "Invalid login error not displayed!"
        );

        Log.info("PASS: Invalid login verified");
    }

    // 3. Empty username
    @Test
    public void verifyEmptyUsername() {

        Log.info("Starting empty username validation test");

        LoginPage loginPage = new LoginPage(getDriver());
        loginPage.login("", "secret_sauce");

        String error = loginPage.getErrorMessage();

        Assert.assertTrue(
            error.contains("Username is required"),
            "Empty username validation failed!"
        );

        Log.info("PASS: Empty username validation verified");
    }

    // 4. Empty password
    @Test
    public void verifyEmptyPassword() {

        Log.info("Starting empty password validation test");

        LoginPage loginPage = new LoginPage(getDriver());
        loginPage.login("standard_user", "");

        String error = loginPage.getErrorMessage();

        Assert.assertTrue(
            error.contains("Password is required"),
            "Empty password validation failed!"
        );

        Log.info("PASS: Empty password validation verified");
    }

    // 5. Locked user
    @Test
    public void verifyLockedUserLogin() {

        Log.info("Starting locked user authentication test");

        LoginPage loginPage = new LoginPage(getDriver());
        loginPage.login("locked_out_user", "secret_sauce");

        String error = loginPage.getErrorMessage();

        Assert.assertTrue(
            error.contains("locked out"),
            "Locked user was not blocked!"
        );

        Log.info("PASS: Locked user access blocked");
    }

    // 6. Unauthorized inventory access
    @Test
    public void verifyUnauthorizedInventoryAccess() {

        Log.info("Starting unauthorized inventory access test");

        getDriver().get("https://www.saucedemo.com/inventory.html");

        String currentUrl = getDriver().getCurrentUrl();

        Assert.assertFalse(
            currentUrl.contains("inventory.html"),
            "Unauthorized user accessed inventory page!"
        );

        Log.info("PASS: Unauthorized inventory access blocked");
    }
}
