package StepDefinitions;

import io.cucumber.java.en.*;
import org.openqa.selenium.WebDriver;
import pages.westFloridaPage;
import utils.DriverFactory;

public class WestFloridaStepDefinitions {

    private WebDriver driver;
    private westFloridaPage page;

    public WestFloridaStepDefinitions() {
        this.driver = DriverFactory.getDriver();
        this.page = new westFloridaPage(driver);
    }

    @Given("I open the browser and navigate to {string}")
    public void i_open_the_browser_and_navigate_to(String url) {
        page.openUrl(url);
    }

    @And("I dismiss the cookie popup if present")
    public void i_dismiss_the_cookie_popup_if_present() {
        page.dismissCookiesIfPresent();
    }

    @When("I enter {string} in the search bar")
    public void i_enter_in_the_search_bar(String query) {
        page.typeSearchText(query);
    }

    @And("I click on the search button")
    public void i_click_on_the_search_button() {
        page.clickSearchButton();
    }

    @Then("I should see relevant search results")
    public void i_should_see_relevant_search_results() {
        page.verifySearchResults();
    }

    // Programs flow
    @When("I hover over the Programs menu")
    public void i_hover_over_the_programs_menu() {
        page.hoverProgramsMenu();
    }

    @And("I click on the Tobacco submenu")
    public void i_click_on_the_tobacco_submenu() {
        page.clickTobaccoSubmenu();
    }

    @And("I click on Quit Tobacco article")
    public void i_click_on_quit_tobacco_article() {
        page.clickQuitTobaccoArticle();
    }

    @And("I go back to the Programs menu")
    public void i_go_back_to_the_programs_menu() {
        page.goBackToProgramsMenu();
    }

    @And("I click on Systems Change article")
    public void i_click_on_systems_change_article() {
        page.clickSystemsChangeArticle();
    }

    @And("I click on Training article")
    public void i_click_on_training_article() {
        page.clickTrainingArticle();
    }

    // My Account Registration
    @When("I hover over the My Account menu")
    public void i_hover_over_the_my_account_menu() {
        page.hoverMyAccountMenu();
    }

    @And("I click on Register")
    public void i_click_on_register() {
        page.clickRegister();
    }

    @And("I enter {string} as the username")
    public void i_enter_as_the_username(String username) {
        page.enterUsername(username);
    }

    @And("I enter {string} as the email")
    public void i_enter_as_the_email(String email) {
        page.enterEmail(email);
    }

    @And("I enter {string} as the password")
    public void i_enter_as_the_password(String password) {
        page.enterPassword(password);
    }

    @Then("I should manually complete the CAPTCHA")
    public void i_should_manually_complete_the_captcha() {
        System.out.println("⚠ Please complete CAPTCHA manually.");
    }
}
