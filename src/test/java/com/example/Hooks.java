package com.example;

import com.example.util.DriverManager;
import com.example.util.TestConfig;
import com.example.util.TestLogger;
import io.cucumber.java.After;
import io.cucumber.java.Scenario;
import org.openqa.selenium.WebDriver;

public class Hooks {

    @After
    public void tearDown(Scenario scenario) {
        boolean closeBrowser = Boolean.parseBoolean(TestConfig.get("close.browser", "true"));
        WebDriver driver = DriverManager.getDriver();

        if (closeBrowser && driver != null) {
            try {
                driver.quit();
                TestLogger.info("Browser closed after scenario: " + scenario.getName());
            } catch (Exception ignored) {
                // ignore cleanup failures
            }
        } else if (!closeBrowser) {
            TestLogger.info("Browser left open for inspection after scenario: " + scenario.getName());
        }

        DriverManager.clearDriver();
        TestLogger.shutdown();
    }
}
