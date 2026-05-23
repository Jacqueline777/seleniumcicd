package steps;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.response.Response;
import payload.UserPayload;
import process.UserProcess;
import service.UserService;

public class Apisteps {

    UserService userService = new UserService();
    UserProcess userProcess = new UserProcess();
    UserPayload userPayload = new UserPayload();

    Response response;
    @Given("user has valid payload")
    public void userHasValidPayload() {
        userProcess.validatePayload();
    }

    @When("user sends POST request")
    public void userSendsPOSTRequest() {
        response =  userService.sendEmailService();
    }

    @Then("user should get status code {int}")
    public void userShouldGetStatusCode(int arg0) {
        userProcess.validateStatusCode(response,arg0);
    }

    @Given("we have a valid payload")
    public void weHaveAValidPayload() {

        userProcess.validatePayload();
    }
}
