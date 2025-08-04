package com.janitri.base;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {

    WebDriver driver;

    public LoginPage(WebDriver driver) {
        this.driver = driver;
    }

    // Locators
    By userId = By.id("user_email");
    By password = By.id("user_password");
    By loginBtn = By.xpath("//button[@type='submit']");
    By eyeIcon = By.xpath("//button[contains(@class, 'eye-icon')]"); 
    By errorMsg = By.xpath("//div[contains(@class, 'error-message')]"); 

    // Actions
    public void enterUsername(String uname) {
        driver.findElement(userId).sendKeys(uname);
    }

    public void enterPassword(String pwd) {
        driver.findElement(password).sendKeys(pwd);
    }

    public void clickLogin() {
        driver.findElement(loginBtn).click();
    }

    public boolean isLoginButtonEnabled() {
        return driver.findElement(loginBtn).isEnabled();
    }

    public void togglePasswordVisibility() {
        driver.findElement(eyeIcon).click();
    }

    public String getErrorMessage() {
        return driver.findElement(errorMsg).getText();
    }
}
