
package com.automation.stepdefinitions;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

import com.automation.pages.LoginPage;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;

public class LoginSteps {

    // Creating LoginPage object
    LoginPage loginPage = new LoginPage();

    // Given: Open login page
    @Given("I am on the login page")
    public void iAmOnTheLoginPage() {

        loginPage.open();
    }

    // When: Enter credentials and click login
    @When("I log in using username {string} and password {string}")
    public void iLogInUsingUsernameAndPassword(
            String username, String password) {

        loginPage.login(username, password);
    }

    // Then: Verify successful login
    @Then("I should be redirected to the products page")
    public void iShouldBeRedirectedToTheProductsPage() {

        assertTrue(
            "Products page was not displayed!",
            loginPage.isProductsPageDisplayed()
        );
    }

    // Then: Verify invalid login error
    @Then("I should see the error message {string}")
    public void iShouldSeeTheErrorMessage(String expectedMessage) {

        String actualMessage = loginPage.getErrorMessage();

        assertEquals(expectedMessage, actualMessage);
    }
}
