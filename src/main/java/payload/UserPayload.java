package payload;

import org.json.JSONObject;
import process.JsonProcess;

public class UserPayload {
    public static String createUserPayload() {

        JSONObject json = new JSONObject();

        json.put("email",JsonProcess.getData("email"));


        return json.toString();

    }
    public static String sendEmailFunctionality(){
        JSONObject json = new JSONObject();
        json.put("email","jaczeboso@gmail.com");
//        json.put("name","Jacqueline");
//        {
//            "email":"jaczeboso@gmail.com",
//        "name":"Jacqueline"
//        }
        System.out.println(json.toString());
        return json.toString();


    }
}
