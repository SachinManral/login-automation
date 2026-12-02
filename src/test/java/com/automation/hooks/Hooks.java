
package com.automation.hooks;

import com.automation.driver.DriverManager;

import io.cucumber.java.Before;
import io.cucumber.java.After;

public class Hooks {

    @Before
    public void setUp() {

        System.out.println("Starting browser...");
        DriverManager.createDriver();
    }

    @After
    public void tearDown() {

        System.out.println("Closing browser...");
        DriverManager.quitDriver();
    }
}
