package stepdefinitions;

import factory.DriverFactory;
import io.cucumber.java.en.*;
import pages.LoginPage;
import utils.ConfigReader;

import java.util.Properties;

import org.testng.Assert;


public class LoginSteps {

    LoginPage loginPage;
    Properties prop;

    @Given("user is on login page")
    public void user_is_on_login_page() {
        prop = ConfigReader.init_prop();
        DriverFactory.getDriver().get(prop.getProperty("url"));
        loginPage = new LoginPage(DriverFactory.getDriver());
    }

    @When("user enters username and password")
    public void user_enters_credentials() {
        loginPage.enterUsername(prop.getProperty("username"));
        loginPage.enterPassword(prop.getProperty("password"));
    }
    
    @When("user enters invalid username and password")
    public void user_enters_invalid_credentials() {
        loginPage.enterUsername(prop.getProperty("invalidusername"));
        loginPage.enterPassword(prop.getProperty("invalidpassword"));
    }
    
    
    

    @When("clicks on login button")
    public void clicks_login() {
        loginPage.clickLogin();
    }

    @Then("user should navigate to dashboard")
    public void verify_dashboard() {
        Assert.assertTrue(loginPage.isDashboardDisplayed());
    }
    
    
    @Then("user should see failure message")
    public void verify_failureMsg() {
        Assert.assertTrue(loginPage.isFailuresMSGDisplayed());
        

    }
    
    @Then("validate error message")
    public void validateErrorMessage() {
      
        
        Assert.assertEquals(loginPage.getFailureText(), "Invalid credentialsss" );
    }
}