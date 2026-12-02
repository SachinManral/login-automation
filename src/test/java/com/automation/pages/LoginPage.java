
package com.automation.pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.automation.driver.DriverManager;

public class LoginPage {

    // Login page URL
    private final String URL = "https://www.saucedemo.com/";

    // Locators
    private final By usernameField =
            By.cssSelector("[data-test='username']");

    private final By passwordField =
            By.cssSelector("[data-test='password']");

    private final By loginButton =
            By.cssSelector("[data-test='login-button']");

    private final By errorMessage =
            By.cssSelector("[data-test='error']");

    private final By productsTitle =
            By.cssSelector("[data-test='title']");

    // Explicit wait
    private WebDriverWait getWait() {
        return new WebDriverWait(
                DriverManager.getDriver(),
                Duration.ofSeconds(10)
        );
    }

    // Open login page
    public void open() {
        DriverManager.getDriver().get(URL);
    }

    // Enter username
    public void enterUsername(String username) {

        WebElement usernameElement =
                getWait().until(
                    ExpectedConditions.visibilityOfElementLocated(usernameField)
                );

        usernameElement.sendKeys(username);
    }

    // Enter password
    public void enterPassword(String password) {

        WebElement passwordElement =
                getWait().until(
                    ExpectedConditions.visibilityOfElementLocated(passwordField)
                );

        passwordElement.sendKeys(password);
    }

    // Click login button
    public void clickLoginButton() {

        WebElement button =
                getWait().until(
                    ExpectedConditions.elementToBeClickable(loginButton)
                );

        button.click();
    }

    // Perform complete login operation
    public void login(String username, String password) {

        enterUsername(username);
        enterPassword(password);
        clickLoginButton();
    }

    // Verify successful login
    public boolean isProductsPageDisplayed() {

        try {
            WebElement title =
                    getWait().until(
                        ExpectedConditions.visibilityOfElementLocated(productsTitle)
                    );

            return title.getText().equals("Products");

        } catch (org.openqa.selenium.TimeoutException e) {
            return false;
        }
    }

    // Get login error message
    public String getErrorMessage() {

        return getWait()
                .until(
                    ExpectedConditions.visibilityOfElementLocated(errorMessage)
                )
                .getText();
    }
}
