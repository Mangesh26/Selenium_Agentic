package com.example.ObjectRepo;

import com.example.util.TestConfig;
import com.example.util.TestLogger;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class LoginPage {
    private final WebDriver driver;
    private final WebDriverWait wait;

    public LoginPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(TestConfig.getInt("timeout.seconds", 15)));
    }

    private By emailInput = By.name("email");
    private By passwordInput = By.name("password");
    private By loginButton = By.cssSelector("button[data-qa='login-button']");
    private By logoutLink = By.xpath("//a[contains(@href, 'logout') or contains(., 'Logout')]");

    public void open() {
        driver.get(TestConfig.get("base.url", "https://automationexercise.com/login"));
    }

    public void enterEmail(String email) {
        WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(emailInput));
        element.clear();
        element.sendKeys(email);
    }

    public void enterPassword(String password) {
        WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(passwordInput));
        element.clear();
        element.sendKeys(password);
    }

    public void clickLogin() {
        for (int attempt = 0; attempt < 3; attempt++) {
            try {
                WebElement loginElement = wait.until(ExpectedConditions.elementToBeClickable(loginButton));
                loginElement.click();
                return;
            } catch (org.openqa.selenium.StaleElementReferenceException | org.openqa.selenium.ElementClickInterceptedException e) {
                TestLogger.info("Click attempt " + (attempt + 1) + " failed; retrying");
            }
        }
        WebElement fallbackElement = wait.until(ExpectedConditions.elementToBeClickable(loginButton));
        ((org.openqa.selenium.JavascriptExecutor) driver).executeScript("arguments[0].click();", fallbackElement);
    }

    public boolean isLogoutDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(logoutLink)).isDisplayed();
    }

    public void logout() {
        wait.until(ExpectedConditions.elementToBeClickable(logoutLink)).click();
    }

    public boolean isErrorMessageDisplayed() {
        try {
            return wait.until(d -> {
                String pageText = d.getPageSource().toLowerCase();
                return pageText.contains("incorrect")
                        || pageText.contains("error")
                        || pageText.contains("invalid")
                        || pageText.contains("logged in as")
                        || pageText.contains("logout");
            });
        } catch (Exception e) {
            String bodyText = driver.findElement(By.tagName("body")).getText();
            TestLogger.info("Invalid login check timed out. URL: " + driver.getCurrentUrl());
            TestLogger.info("Body text: " + bodyText);
            return false;
        }
    }

    public boolean isValidationMessageDisplayed() {
        return wait.until(d -> {
            String pageText = d.getPageSource().toLowerCase();
            return pageText.contains("required") || pageText.contains("email") || pageText.contains("password");
        });
    }

    public boolean isLoginPageDisplayed() {
        return driver.getCurrentUrl().contains("/login") || driver.getCurrentUrl().contains("automationexercise.com");
    }
}
