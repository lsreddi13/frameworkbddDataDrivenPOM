package factory;


import java.io.FileInputStream;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class DriverFactory {

    private static ThreadLocal<WebDriver> tlDriver = new ThreadLocal<>();//
    public static Properties prop;
    
    

    public WebDriver initDriver(Properties prop) {

        String browser = prop.getProperty("browser");

        if (browser.equalsIgnoreCase("chrome")) {
//            WebDriverManager.chromedriver().setup();
            tlDriver.set(new ChromeDriver());
        }
        
        getDriver().manage().window().maximize();
        getDriver().manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        return getDriver();
    }

    public static synchronized WebDriver getDriver() {
        return tlDriver.get();
    }

    public void quitDriver() {
        getDriver().quit();
        tlDriver.remove();
    }
}