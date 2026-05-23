package steps;

import base.DriverFactory;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.WebDriver;
import pages.LoginProcess;
import process.LoginAssertions;

public class MyStepdefs {
    WebDriver driver;
    @And("I have {string} username")
    public void iHaveUsername(String arg0) {
        LoginProcess.enterDetailsById("username","admin");

    }

    @And("I have {string} as my password")
    public void iHaveAsMyPassword(String arg0) {
        LoginProcess.enterDetailsById("password","admin");
    }

    @When("I click login button")
    public void iClickLoginButton() {
        LoginProcess.clickIdButton("loginbtn");
    }

    @Then("I should successfully login")
    public void iShouldSuccessfullyLogin() {
    }

    @Given("I access to {string}")
    public void iAccessTo(String arg0) {
        LoginProcess.openlink(arg0);
    }

    @And("I click on Login link")
    public void iClickOnLoginLink() {
        LoginProcess.clickXpathButton("/html/body/div[2]/nav/div[2]/div/div/span/a");
    }

    @Then("I should not successfully login")
    public void iShouldNotSuccessfullyLogin() {
        LoginAssertions.assertVisibilityById("loginerrormessage");
    }
}
