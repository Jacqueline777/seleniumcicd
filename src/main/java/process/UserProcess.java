package process;

import io.restassured.response.Response;
import org.testng.Assert;
import payload.UserPayload;

public class UserProcess {

    UserPayload userPayload = new UserPayload();
    public void validateStatusCode(Response response, int expectedCode) {

        Assert.assertEquals(
                response.getStatusCode(),
                expectedCode
        );
    }

    public void validatePayload(){
//        Assert.assertEquals(userPayload.sendEmailFunctionality(),"email");
    }
    public void validateField(Response response, String jsonPath, String expectedValue) {

        Assert.assertEquals(
                response.jsonPath().getString(jsonPath),
                expectedValue
        );
    }
    public void validPayload(Response response) {
        Assert.assertNotNull(response.jsonPath().get("status"));
    }
    public void validateNotNull(Response response, String jsonPath) {

        Assert.assertNotNull(
                response.jsonPath().getString(jsonPath)
        );
    }
}
