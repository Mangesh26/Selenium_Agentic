package com.example.StepDefination;

import com.example.ObjectRepo.LoginPage;
import com.example.util.DriverManager;
import com.example.util.TestConfig;
import com.example.util.TestLogger;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;
import org.junit.Assert;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class LoginSteps {
    private WebDriver driver;
    private LoginPage loginPage;

    @Given("the user is on the login page")
    public void theUserIsOnTheLoginPage() {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--start-maximized");
        options.addArguments("--disable-notifications");
        driver = new ChromeDriver(options);
        DriverManager.setDriver(driver);
        loginPage = new LoginPage(driver);
        TestLogger.info("Opened browser and navigated to login page");
        loginPage.open();
    }

    @When("the user enters the registered email and password")
    public void theUserEntersTheRegisteredEmailAndPassword() {
        String email = TestConfig.get("registered.email");
        String password = TestConfig.get("registered.password");
        loginPage.enterEmail(email);
        loginPage.enterPassword(password);
    }

    @When("the user enters the email {string} and password {string}")
    public void theUserEntersTheEmailAndPassword(String email, String password) {
        TestLogger.info("Entering credentials for email: " + email);
        loginPage.enterEmail(email);
        loginPage.enterPassword(password);
    }

    @When("the user clicks the login button")
    public void theUserClicksTheLoginButton() {
        TestLogger.info("Clicking login button");
        loginPage.clickLogin();
        
    }

    @Then("the user should be on the home page")
    public void theUserShouldBeOnTheHomePage() {
        Assert.assertTrue("User should be on the home page", driver.getCurrentUrl().contains("automationexercise.com") && !driver.getCurrentUrl().contains("/login"));
        TestLogger.info("Login assertion passed; user reached the home page");
    }

    @Then("the logout link should be displayed")
    public void theLogoutLinkShouldBeDisplayed() {
        Assert.assertTrue("Logout link should be displayed", loginPage.isLogoutDisplayed());
        TestLogger.info("Logout link is visible");
    }

    @When("the user clicks the logout link")
    public void theUserClicksTheLogoutLink() {
        TestLogger.info("Clicking logout link");
        loginPage.logout();
    }

    @Then("the user should be redirected to the login page")
    public void theUserShouldBeRedirectedToTheLoginPage() {
        Assert.assertTrue("User should be redirected to the login page", loginPage.isLoginPageDisplayed());
        TestLogger.info("Logout completed; browser will be closed by the scenario hook");
    }

    @Then("an error message should be displayed")
    public void anErrorMessageShouldBeDisplayed() {
        Assert.assertTrue("An error message should be displayed for invalid credentials", loginPage.isErrorMessageDisplayed());
        TestLogger.info("Invalid credentials assertion passed");
    }

    @Then("a validation message should be displayed")
    public void aValidationMessageShouldBeDisplayed() {
        Assert.assertTrue("A validation message should be displayed for empty credentials", loginPage.isValidationMessageDisplayed());
        TestLogger.info("Empty credentials assertion passed");
    }
}
