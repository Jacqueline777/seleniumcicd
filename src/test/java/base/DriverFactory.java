package base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.chrome.ChromeOptions;

public class DriverFactory {
    public static WebDriver driver;
    public static void initDriver() {
        WebDriverManager.chromedriver().setup();
           ChromeOptions options = new ChromeOptions();
           options.addArguments("--headless=new");
           driver = new ChromeDriver(options);
           driver.manage().window().maximize();
    }
    public static WebDriver getDriver() {
        return driver;
    }
    public static void quitDriver() {
         driver.quit();
    }
}


