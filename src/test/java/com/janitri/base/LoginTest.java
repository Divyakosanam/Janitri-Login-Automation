package com.janitri.base;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.janitri.base.BaseTest;
import com.janitri.base.LoginPage;

public class LoginTest extends BaseTest {

    @Test
    public void testLoginButtonDisabledWhenFieldsAreEmpty() {
        LoginPage login = new LoginPage(driver);
        boolean isEnabled = login.isLoginButtonEnabled();
        Assert.assertFalse(isEnabled, "Login button should be disabled when fields are empty.");
    }

    @Test
    public void testInvalidLoginShowErrorMsg() {
        LoginPage login = new LoginPage(driver);
        login.enterUsername("invalid@janitri.in");
        login.enterPassword("wrongpassword");
        login.clickLogin();

        String error = login.getErrorMessage();
        System.out.println("Error Message: " + error);
        Assert.assertTrue(error.contains("Invalid") || error.length() > 0, "Error message should appear.");
    }

    @Test
    public void testPasswordMaskedButton() {
        LoginPage login = new LoginPage(driver);
        login.enterPassword("secret123");
        login.togglePasswordVisibility(); // should unmask
        // visually check or automate if field type changed from "password" to "text"
        System.out.println("Password visibility toggled (Check manually)");
    }
}
