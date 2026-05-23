package service;

import endpoints.UserEndpoints;
import payload.UserPayload;
import io.restassured.response.Response;

import static io.restassured.RestAssured.given;

public class UserService {
    public Response sendEmailService() {

        return given()
                .header("Content-Type", "application/json")
                .body(UserPayload.sendEmailFunctionality())
                .when()
                .post(UserEndpoints.sendEmail);
    }

    public Response getUser() {

        return given()
                .when()
                .get(UserEndpoints.baseUrl + "/users/2");
    }
}
