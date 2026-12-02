
package com.automation.driver;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class DriverManager {

    // WebDriver instance
    private static WebDriver driver;

    // Initialize Chrome browser
    public static void createDriver() {

        if (driver == null) {

            ChromeOptions options = new ChromeOptions();

            // Open browser maximized
            options.addArguments("--start-maximized");

            // Initialize ChromeDriver
            driver = new ChromeDriver(options);

            System.out.println("Chrome browser launched successfully!");
        }
    }

    // Return the current WebDriver instance
    public static WebDriver getDriver() {

        if (driver == null) {
            throw new IllegalStateException(
                "WebDriver is not initialized. Call createDriver() first."
            );
        }

        return driver;
    }

    // Close browser and release resources
    public static void quitDriver() {

        if (driver != null) {

            driver.quit();
            driver = null;

            System.out.println("Browser closed successfully!");
        }
    }
}
