package pages;

import base.DriverFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import io.restassured.response.Response;
import org.testng.Assert;

public class LoginProcess {
    public static WebDriver driver = DriverFactory.getDriver();

    public static void openlink(String arg0) {
        driver.get(arg0);
    }
    public static void clickXpathButton(String xpathstring) {
        driver.findElement( By.xpath(xpathstring)).click();
    }
    public void validateStatusCode(Response response, int expectedCode) {

        Assert.assertEquals(
                response.getStatusCode(),
                expectedCode
        );
    }

    public static void enterDetailsById(String idvalue, String texttoenter) {
        driver.findElement( By.id(idvalue)).sendKeys(texttoenter);
    }

    public static void clickIdButton(String idvalue){
        driver.findElement(By.id(idvalue)).click();
    }

}

