package process;

import org.json.JSONObject;

import java.io.InputStream;
import java.util.Scanner;

public class JsonProcess {

    public static String getData(String key) {

        try {

            InputStream is = JsonProcess.class
                    .getClassLoader()
                    .getResourceAsStream("testdata/loginData.json");

            if (is == null) {
                throw new RuntimeException("JSON file not found in resources");
            }

            String content = new Scanner(is, "UTF-8")
                    .useDelimiter("\\A")
                    .next();

            JSONObject jsonObject = new JSONObject(content);

            return jsonObject.getString(key);

        } catch (Exception e) {

            e.printStackTrace();
            return null;
        }
    }
}