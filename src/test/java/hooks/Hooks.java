package hooks;
import base.DriverFactory;
import io.cucumber.java.After;
import io.cucumber.java.AfterStep;
import io.cucumber.java.Before;
import io.cucumber.java.BeforeStep;

public class Hooks {
        @BeforeStep
        public void setUp() {
            DriverFactory.initDriver();
        }
//        @AfterStep
//        public void tearDown() {
//            DriverFactory.quitDriver();
//        }
    }


