# Selenium Cucumber Login Automation

A browser-based login automation testing project built using **Java, Selenium WebDriver, Maven, Cucumber BDD, and JUnit 4**.

The project automates login functionality on [SauceDemo](https://www.saucedemo.com/) and validates both successful and unsuccessful authentication scenarios using a real Chrome browser.

<p align="center">
  <img src="https://img.shields.io/badge/Java-21-orange?logo=openjdk" alt="Java 21" />
  <img src="https://img.shields.io/badge/Maven-Build-C71A36?logo=apachemaven" alt="Maven" />
  <img src="https://img.shields.io/badge/Selenium-WebDriver-43B02A?logo=selenium" alt="Selenium" />
  <img src="https://img.shields.io/badge/Cucumber-BDD-23D96C?logo=cucumber" alt="Cucumber" />
  <img src="https://img.shields.io/badge/JUnit-4.13.2-25A162?logo=junit5" alt="JUnit" />
</p>

---

## Overview

This project demonstrates how to build a structured web automation testing framework using Selenium WebDriver and Cucumber.

It follows the **Page Object Model (POM)** design pattern to separate page interactions from test logic and uses Cucumber's Gherkin syntax to describe test scenarios in a readable format.

### Key Features

- Automated login testing using Selenium WebDriver.
- Real Chrome browser execution (non-headless).
- Behaviour-Driven Development using Cucumber.
- Page Object Model for maintainable test code.
- Reusable browser setup and teardown using Cucumber Hooks.
- JUnit assertions for result verification.
- HTML and JSON test execution reports.
- Maven-based dependency management and test execution.

---

## Tech Stack

| Technology         | Purpose                         |
| ------------------ | ------------------------------- |
| Java 21            | Programming language            |
| Maven              | Build and dependency management |
| Selenium WebDriver | Browser automation              |
| Cucumber           | Behaviour-Driven Development    |
| Gherkin            | Writing test scenarios          |
| JUnit 4            | Test execution and assertions   |
| Jackson            | Cucumber report serialization   |
| Chrome             | Browser under test              |

---

## Project Structure

```text
login-automation/
│
├── src/
│   └── test/
│       ├── java/
│       │   └── com/
│       │       └── automation/
│       │           ├── driver/
│       │           │   └── DriverManager.java
│       │           │
│       │           ├── hooks/
│       │           │   └── Hooks.java
│       │           │
│       │           ├── pages/
│       │           │   └── LoginPage.java
│       │           │
│       │           ├── runner/
│       │           │   └── TestRunner.java
│       │           │
│       │           └── stepdefinitions/
│       │               └── LoginSteps.java
│       │
│       └── resources/
│           └── features/
│               └── login.feature
│
├── .gitignore
├── pom.xml
└── README.md
```

### Package Responsibilities

| Package / Class   | Responsibility                                        |
| ----------------- | ----------------------------------------------------- |
| `driver`          | WebDriver initialization and browser management       |
| `hooks`           | Browser setup and teardown before and after scenarios |
| `pages`           | Web elements, locators, and page interactions         |
| `stepdefinitions` | Java implementation of Gherkin steps                  |
| `runner`          | Cucumber execution configuration                      |
| `features`        | Login test scenarios written in Gherkin               |

---

## Application Under Test

**Website:** [SauceDemo](https://www.saucedemo.com/)

SauceDemo is a demo web application used for practising and demonstrating web automation testing.

### Test Credentials

| Credential | Value           |
| ---------- | --------------- |
| Username   | `standard_user` |
| Password   | `secret_sauce`  |

These are publicly provided demo credentials, not personal account credentials.

---

## Test Scenarios

The project currently covers two login scenarios.

### 1. Successful Login

**Objective:** Verify that a user can log in with valid credentials.

```gherkin
Scenario: Successful login with valid credentials
  Given I am on the login page
  When I log in using username "standard_user" and password "secret_sauce"
  Then I should be redirected to the products page
```

**Expected Result:** The user is redirected to the Products page.

### 2. Unsuccessful Login

**Objective:** Verify that the application rejects an incorrect password.

```gherkin
Scenario: Unsuccessful login with invalid credentials
  Given I am on the login page
  When I log in using username "standard_user" and password "wrong_password"
  Then I should see the error message
```

**Expected Result:** The application displays an appropriate authentication error.

---

## Getting Started

### Prerequisites

Make sure the following tools are installed:

- Java JDK 21
- Apache Maven
- Eclipse IDE (or another Java IDE)
- Google Chrome
- Git

### 1. Clone the Repository

```bash
git clone https://github.com/SachinManral/login-automation.git
```

Navigate to the project:

```bash
cd login-automation
```

### 2. Import into Eclipse

1. Open Eclipse IDE.
2. Select `File → Import`.
3. Select `Maven → Existing Maven Projects`.
4. Browse to the cloned project directory.
5. Select the project and click Finish.
6. Update Maven dependencies if required.

### 3. Run the Tests

Execute the following command from the project root:

```bash
mvn clean test
```

Alternatively, in Eclipse:

1. Open `TestRunner.java`.
2. Right-click the file.
3. Select `Run As → JUnit Test`.

Selenium Manager handles browser driver setup automatically, so a manually downloaded ChromeDriver is not normally required.

---

## Test Reports

After test execution, Cucumber generates HTML and JSON reports.

```text
target/
└── cucumber-reports/
    ├── cucumber.html
    └── cucumber.json
```

Open `cucumber.html` in a browser to inspect:

- Feature execution results.
- Scenario status.
- Individual step results.
- Passed and failed steps.

The generated `target/` directory is excluded from Git through `.gitignore`.

---

## Execution Summary

The initial login automation run completed successfully.

| Test Metric      | Result |
| ---------------- | ------ |
| Total scenarios  | 2      |
| Passed scenarios | 2      |
| Failed scenarios | 0      |
| Passed steps     | 6      |
| Failed steps     | 0      |

Both valid and invalid login scenarios were verified successfully.

---

## Framework Design

The project follows the Page Object Model and separates the automation workflow into distinct layers:

```text
Feature File (Gherkin)
        |
        v
Step Definitions
        |
        v
Page Object Model
        |
        v
WebDriver Manager
        |
        v
Chrome Browser
        |
        v
JUnit Assertions
```

Cucumber Hooks manage the browser lifecycle, while the Test Runner connects feature files, step definitions, and report generation.

---

## Future Improvements

Potential enhancements for this project include:

- Data-driven testing using Scenario Outline and Examples.
- Additional login scenarios and negative test cases.
- Screenshot capture on test failure.
- Cross-browser testing with Firefox and Edge.
- Improved reporting and execution diagnostics.
- Integration with GitHub Actions for automated test execution.

---

## Author

**Sachin Manral**

B.Tech CSE (AI & ML)

- GitHub: [SachinManral](https://github.com/SachinManral)

---

<p align="center">
  <b>Built to learn and demonstrate practical Selenium WebDriver and Cucumber automation testing.</b>
</p>
