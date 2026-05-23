package process;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import pages.LoginProcess;
import org.json.JSONObject;
import java.io.File;
import java.nio.file.Files;
import java.time.Duration;

public class LoginAssertions {


    static WebDriver driver = LoginProcess.driver;
    public static void assertVisibilityById(String args) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
        WebElement loginerrormessageelement = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id(args)));

        Assert.assertEquals(loginerrormessageelement.getText(),"Invalid login, please try again");

    }


    public static String getData(String key) {

        try {

            String content = new String(
                    Files.readAllBytes(
                            new File("src/test/resources/testdata/loginData.json").toPath()
                    )
            );
            JSONObject jsonObject = new JSONObject(content);

            return jsonObject.getString(key);

        } catch (Exception e) {

            e.printStackTrace();
            return null;
        }
    }
}
