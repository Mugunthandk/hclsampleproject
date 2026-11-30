package com.example.tests;

import com.example.BaseTest;
import com.example.utilities.Log;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import org.testng.Assert;
import org.testng.annotations.Test;

public class SecurityTest extends BaseTest {

    // 1. Verify HTTPS connection
    @Test
    public void verifySecureHTTPSConnection() {

        Log.info("Starting HTTPS security test");

        String currentUrl = getDriver().getCurrentUrl();

        Assert.assertTrue(
            currentUrl.startsWith("https://"),
            "Website is not using HTTPS!"
        );

        Log.info("PASS: HTTPS connection verified");
    }

    // 2. Verify password field masking
    @Test
    public void verifyPasswordFieldMasking() {

        Log.info("Starting password masking test");

        WebElement passwordField =
            getDriver().findElement(By.id("password"));

        String fieldType =
            passwordField.getAttribute("type");

        Assert.assertEquals(
            fieldType,
            "password",
            "Password field is not masked!"
        );

        Log.info("PASS: Password field masking verified");
    }

    // 3. Verify password is not exposed in page source
    @Test
    public void verifyPasswordNotPrepopulated() {

        Log.info("Starting password exposure check");

        WebElement passwordField =
            getDriver().findElement(By.id("password"));

        String fieldValue =
            passwordField.getAttribute("value");

        Assert.assertTrue(
            fieldValue == null || fieldValue.isEmpty(),
            "Password field contains a prefilled value!"
        );

        Log.info("PASS: Password field is not prepopulated");
    }
}
