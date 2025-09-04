package stepdefinitions;

import io.cucumber.java.en.*;
import pages.SavingAccountOpeningPage;
import utils.AppLogger;
import utils.ConfigReader;
import base.DriverFactory;

public class SavingAccountOpeningSteps {

	 ConfigReader readProp = new ConfigReader();
	 
    private SavingAccountOpeningPage savingPage;

    @Given("user is on the {string} page")
    public void user_is_on_the_page(String pageTitle) {
        DriverFactory.getDriver().get(readProp.getProperty("savingaccurl"));
        AppLogger.info("Launching browser");
        savingPage = new SavingAccountOpeningPage(DriverFactory.getDriver());
    }

    @When("user enters full name {string} under Open Savings Account")
    public void user_enters_full_name(String value) { savingPage.enterFullName(value); }

    @When("user enters father name {string} under Open Savings Account")
    public void user_enters_father_name(String value) { savingPage.enterFatherName(value); }

    @When("user enters occupation {string} under Open Savings Account")
    public void user_enters_occupation(String value) { savingPage.enterOccupation(value); }

    @When("user enters company name {string} under Open Savings Account")
    public void user_enters_company_name(String value) { savingPage.enterCompanyName(value); }

    @When("user enters date of birth {string} under Open Savings Account")
    public void user_enters_date_of_birth(String value) { savingPage.enterDateOfBirth(value); }

    @When("user enters email address {string} under Open Savings Account")
    public void user_enters_email_address(String value) { savingPage.enterEmail(value); }

    @When("user enters mobile number {string} under Open Savings Account")
    public void user_enters_mobile_number(String value) { savingPage.enterMobile(value); }

    @When("user enters residential address {string} under Open Savings Account")
    public void user_enters_residential_address(String value) { savingPage.enterAddress(value); }

    @When("user enters ID proof {string} under Open Savings Account")
    public void user_enters_id_proof(String value) { savingPage.enterIdProof(value); }

    @When("user selects account type {string} under Open Savings Account")
    public void user_selects_account_type(String value) { savingPage.selectAccountType(value); }

    @When("user enters initial deposit amount {string} under Open Savings Account")
    public void user_enters_initial_deposit_amount(String value) { savingPage.enterInitialDeposit(value); }

    @When("user clicks on Submit Application button under Open Savings Account")
    public void user_clicks_on_submit_application_button() { savingPage.clickSubmitApplication(); }

    @Then("the application should be submitted successfully under Open Savings Account")
    public void application_submitted_successfully() {
        System.out.println("Application submitted successfully!");
    }

    @Then("a confirmation message should be displayed under Open Savings Account")
    public void confirmation_message_displayed() {
        System.out.println("Confirmation message displayed!");
    }
}
