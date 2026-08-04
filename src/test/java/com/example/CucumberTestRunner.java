package com.example;

import com.example.util.TestLogger;
import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
import org.junit.runner.RunWith;

@RunWith(Cucumber.class)
@CucumberOptions(
        features = "src/test/java/com/example/resource/feature",
        glue = {"com.example.StepDefination", "com.example"},
        plugin = {"pretty", "html:target/cucumber-report.html"}
)
public class CucumberTestRunner {
    static {
        TestLogger.initialize();
    }
}
