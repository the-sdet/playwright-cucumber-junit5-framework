# Playwright Cucumber JUnit5 UI Automation Framework

[![Java](https://img.shields.io/badge/Java-11-orange.svg)](https://www.oracle.com/java/)
[![Playwright](https://img.shields.io/badge/Playwright-1.55.0-green.svg)](https://playwright.dev/java/)
[![Cucumber](https://img.shields.io/badge/Cucumber-7.18.1-brightgreen.svg)](https://cucumber.io/)
[![JUnit5](https://img.shields.io/badge/JUnit5-Platform-blue.svg)](https://junit.org/junit5/)
[![Maven](https://img.shields.io/badge/Maven-Build-red.svg)](https://maven.apache.org/)
[![License: MIT](https://img.shields.io/badge/License-MIT-yellow.svg)](https://opensource.org/licenses/MIT)

A comprehensive, production-ready UI test automation framework built with **Playwright**, **Cucumber (BDD)**, and **JUnit5** using **Java**. Designed for scalability, parallel execution, and multi-browser/multi-device support.

---

## 📑 Table of Contents

- [About the Framework](#about-the-framework)
- [Tech Stack](#tech-stack)
- [Project Structure](#project-structure)
- [Prerequisites](#prerequisites)
- [Getting Started](#getting-started)
- [Configuration](#configuration)
- [Running Tests](#running-tests)
- [Writing Tests](#writing-tests)
- [Parallel Execution](#parallel-execution)
- [Reports](#reports)
- [Key Features](#key-features)
- [Author](#author)

---

## 📖 About the Framework

This framework provides a robust foundation for UI automation using the Playwright browser automation library combined with the BDD (Behavior Driven Development) approach via Cucumber. It supports local and remote execution across multiple browsers and devices, with thread-safe parallel test execution out of the box.

---

## 🛠 Tech Stack

| Technology | Version | Purpose |
|---|---|---|
| Java | 11+ | Programming Language |
| Playwright | 1.55.0 | Browser Automation |
| Cucumber | 7.18.1 | BDD Framework |
| JUnit5 Platform | 1.9.2 | Test Runner |
| Maven | 3+ | Build Tool |
| Log4j2 | 2.25.3 | Logging |
| Lombok | 1.18.20 | Boilerplate Reduction |
| ExtentReports | 1.14.0 | Test Reporting |
| Cucumber Reporting | 5.8.0 | Cucumber HTML Reports |
| Apache POI | 5.4.0 | Excel Data Handling |

---

## 📁 Project Structure

```
playwright-cucumber-junit5-framework/
│
├── src/
│   ├── main/
│   │   └── java/
│   │       └── io/github/the_sdet/
│   │           ├── factory/
│   │           │   └── PlaywrightFactory.java      # Browser/Page lifecycle management
│   │           ├── pages/
│   │           │   ├── BasePage.java               # Common page actions
│   │           │   └── LoginPage.java              # Login page object
│   │           ├── globalconstants/
│   │           │   └── Device.java                 # Device viewport constants
│   │           ├── logger/
│   │           │   └── Log.java                    # Log4j2 logger wrapper
│   │           └── util/
│   │               └── ConfigReader.java           # Property file reader
│   │
│   └── test/
│       ├── java/
│       │   └── io/github/the_sdet/
│       │       ├── runner/
│       │       │   └── TestRunner.java             # JUnit5 suite runner
│       │       ├── stepdefs/
│       │       │   └── LoginSteps.java             # Step definitions
│       │       └── hooks/
│       │           └── Hooks.java                  # Before/After hooks
│       │
│       └── resources/
│           ├── features/
│           │   └── LoginPage.feature               # BDD feature files
│           ├── config.properties                   # Framework configuration
│           └── extent.properties                   # Extent report config
│
├── testReports/                                    # Generated test reports
├── pom.xml
└── README.md
```

---

## ✅ Prerequisites

Before setting up this project, ensure you have the following installed:

- **Java JDK 11** or higher — [Download](https://www.oracle.com/java/technologies/downloads/)
- **Apache Maven 3.6+** — [Download](https://maven.apache.org/download.cgi)
- **Git** — [Download](https://git-scm.com/downloads)
- A supported browser: **Chrome**, **Firefox**, **Edge**, or **Safari (WebKit)**

Verify your setup:

```bash
java -version
mvn -version
```

---

## 🚀 Getting Started

### 1. Clone the Repository

```bash
git clone https://github.com/the-sdet/playwright-cucumber-junit5-framework.git
cd playwright-cucumber-junit5-framework
```

### 2. Install Dependencies

```bash
mvn clean install -DskipTests
```

### 3. Install Playwright Browsers

Playwright requires its own browser binaries. Run the following after your first build:

```bash
mvn exec:java -e -D exec.mainClass=com.microsoft.playwright.CLI -D exec.args="install"
```

### 4. Run the Tests

```bash
mvn clean test
```

---

## ⚙️ Configuration

All framework-level settings are controlled via `src/test/resources/config.properties`.

```properties
# Browser: chrome | firefox | edge | safari | chromium
browser=chrome

# Execution type: local | remote
execution.type=local

# Remote grid URL (used when execution.type=remote)
remote.url=http://localhost:4444/wd/hub

# Headless mode: true | false
headless.mode=false

# Device type: DESKTOP | MOBILE | TABLET
device=DESKTOP

# Environment: qa | staging | prod
env=qa

# Screenshots: all | failed | none
screenshot=all
```

These values can also be overridden at the command line via Maven `-D` flags (see [Running Tests](#running-tests)).

---

## ▶️ Running Tests

### Run All Tests (Default Config)

```bash
mvn clean test
```

### Run with a Specific Browser

```bash
mvn clean test -Dbrowser=firefox
mvn clean test -Dbrowser=edge
mvn clean test -Dbrowser=safari
```

### Run in Headless Mode

```bash
mvn clean test -Dheadless.mode=true
```

### Run on a Specific Device

```bash
mvn clean test -Ddevice=MOBILE
mvn clean test -Ddevice=TABLET
```

### Run Against a Specific Environment

```bash
mvn clean test -Denv=staging
```

### Run on a Remote Grid

```bash
mvn clean test -Dexecution.type=remote -Dremote.url=http://<grid-host>:4444/wd/hub
```

### Run Specific Tags (Cucumber)

```bash
mvn clean test -Dcucumber.filter.tags="@homepage"
mvn clean test -Dcucumber.filter.tags="@smoke and not @wip"
```

---

## ✍️ Writing Tests

### 1. Create a Feature File

Feature files live in `src/test/resources/features/`. Write scenarios in plain Gherkin:

```gherkin
@homepage
Feature: Test Login Swag Labs

  Scenario: Login as Standard User
    Then User logs into the system with user name "standard_user" and password "secret_sauce"
    Then User is logged in and lands on Homepage
    And Gets the list of Inventory displayed
```

### 2. Create a Page Object

Extend `BasePage` and define your locators and actions:

```java
@Getter
public class LoginPage extends BasePage {
    public LoginPage(Page page) {
        super(page);
    }

    String username = "#user-name";
    String password = "#password";
    String loginBtn  = "#login-button";

    public void login(String username, String password) {
        fillText(this.username, username);
        fillText(this.password, password);
        click(loginBtn);
    }
}
```

### 3. Create Step Definitions

Map your Gherkin steps to Java code:

```java
public class LoginSteps {
    LoginPage loginPage = new LoginPage(PlaywrightFactory.getPage());

    @Then("User logs into the system with user name {string} and password {string}")
    public void login(String username, String password) {
        loginPage.login(username, password);
    }
}
```

### 4. Hooks (Before/After)

Browser setup and teardown are managed in `Hooks.java`:

```java
public class Hooks {
    @Before
    public void setUp() {
        PlaywrightFactory.initializePage();
    }

    @After
    public void tearDown() {
        PlaywrightFactory.closePlaywright();
    }
}
```

---

## ⚡ Parallel Execution

The framework supports parallel test execution via Maven Surefire and Cucumber JUnit5.

Enable parallel execution using Maven properties:

```bash
mvn clean test -Dparallel=true -Dthreads=4
```

Or configure defaults in `pom.xml`:

```xml
<parallel>true</parallel>
<threads>4</threads>
```

Thread safety is ensured by `PlaywrightFactory`, which uses `ThreadLocal` to maintain separate `Playwright`, `Browser`, `BrowserContext`, and `Page` instances per thread.

---

## 📊 Reports

After test execution, reports are generated in the `testReports/` directory.

### Extent Report

A rich HTML report with screenshots, step-level details, and execution summaries is generated at:

```
testReports/ExtentReport.html
```

Configure it via `src/test/resources/extent.properties`.

### Cucumber HTML Report (Masterthought)

A detailed Cucumber-specific report is generated during the `verify` phase:

```bash
mvn verify
```

Report output: `testReports/cucumber-html-reports/overview-features.html`

### Cucumber Summary Reporter

A lightweight summary report is also generated using the `cucumber-summary-reporter` plugin, providing a quick overview of pass/fail counts per feature and scenario.

---

## 🌟 Key Features

- **BDD with Cucumber** — Write human-readable test scenarios in Gherkin
- **Multi-Browser Support** — Chrome, Firefox, Edge, Safari (WebKit), and Chromium
- **Multi-Device Support** — Desktop, Mobile, and Tablet viewport emulation
- **Thread-Safe Parallel Execution** — `ThreadLocal` management of Playwright instances
- **Local & Remote Execution** — Supports Playwright remote grid execution
- **Page Object Model** — Clean separation of page logic and test logic
- **Configurable via Properties** — All settings driven by `config.properties`
- **Structured Logging** — Log4j2 integration via a clean `Log` utility class
- **Rich Reporting** — ExtentReports + Masterthought Cucumber HTML Reports
- **Data-Driven Testing** — Apache POI integration for Excel-based test data
- **Screenshot on Failure** — Configurable screenshot capture for debugging

---

## 👤 Author

**Pabitra Swain**
📧 pabitra.swain.work@gmail.com
🌐 [GitHub – the-sdet](https://github.com/the-sdet)

---

> 💡 Found this useful? Give the repo a ⭐ and share it with your team!
