package pages;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {

    WebDriver driver;

    // Locators
    private By username = By.name("username");
    private By password = By.name("password");
    private By loginBtn = By.xpath("//button[@type='submit']");
    private By dashboardText = By.xpath("//h6[text()='Dashboard']");
    private By FailureMSGText = By.xpath("//p[text()='Invalid credentials']");
    
    

    // Constructor
    public LoginPage(WebDriver driver) {
        this.driver = driver;
    }

    // Actions
    public void enterUsername(String user) {
        driver.findElement(username).sendKeys(user);
    }

    public void enterPassword(String pass) {
        driver.findElement(password).sendKeys(pass);
    }

    public void clickLogin() {
        driver.findElement(loginBtn).click();
    }

    public boolean isDashboardDisplayed() {
        return driver.findElements(dashboardText).size() > 0;
    }
    
    
    public boolean isFailuresMSGDisplayed() {
        return driver.findElements(FailureMSGText).size() > 0;
    }
    
    public String getFailureText() {
        return driver.findElement(FailureMSGText).getText();
    }
}