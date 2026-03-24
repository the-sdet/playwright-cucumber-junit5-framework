package io.github.the_sdet.stepdefinitions;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.github.the_sdet.pages.LoginPage;
import org.junit.Assert;

import static io.github.the_sdet.cucumber.CucumberUtils.logToReport;
import static io.github.the_sdet.factory.PlaywrightFactory.getPage;

public class LoginPageSteps {

    LoginPage loginPage = new LoginPage(getPage());

    @Given("Logo is displayed")
    public void logoIsDisplayedOnHomePage() {
        Assert.assertTrue("Logo Not Visible...", loginPage.isLogoDisplayed());
    }

    @Then("User logs into the system with user name {string} and password {string}")
    public void userLogsIntoTheSystemWithUserNameAndPassword(String username, String password) {
        loginPage.login(username, password);
    }

    @Then("User is logged in and lands on Homepage")
    public void userIsLoggedInAndLandsOnHomepage() {
        Assert.assertTrue("Homepage heading Not Visible...", loginPage.isHomePage());
    }

    @And("Gets the list of Inventory displayed")
    public void getsTheListOfInventoryDisplayed() {
        logToReport(loginPage.getInventoryItems().toString());
    }
}