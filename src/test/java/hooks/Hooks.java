package hooks;

import factory.DriverFactory;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import utils.ConfigReader;

import java.util.Properties;

public class Hooks {

    DriverFactory df;
    Properties prop;

    @Before
    public void setup() {
        df = new DriverFactory();
        prop = ConfigReader.init_prop();
        df.initDriver(prop);
    }

    @After
    public void tearDown() {
        df.quitDriver();
    }
}