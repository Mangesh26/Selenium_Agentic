package com.example.StepDefination;

import com.example.ObjectRepo.ProductPage;
import com.example.util.DriverManager;
import com.example.util.TestConfig;
import com.example.util.TestLogger;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.Assert;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class ProductSteps {
    private WebDriver driver;
    private ProductPage productPage;

    @Given("the user launches the browser and opens the home page")
    public void theUserLaunchesTheBrowserAndOpensTheHomePage() {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--start-maximized");
        options.addArguments("--disable-notifications");
        driver = new ChromeDriver(options);
        DriverManager.setDriver(driver);
        productPage = new ProductPage(driver);
        TestLogger.info("Opened browser and loaded home page");
        productPage.openHomePage();
    }

    @When("the user clicks the Products button")
    public void theUserClicksTheProductsButton() {
        productPage.clickProducts();
    }

    @Then("the user should be navigated to the ALL PRODUCTS page")
    public void theUserShouldBeNavigatedToTheAllProductsPage() {
        Assert.assertTrue("User should be navigated to ALL PRODUCTS page", productPage.isAllProductsPageVisible());
    }

    @Then("the products list should be visible")
    public void theProductsListShouldBeVisible() {
        Assert.assertTrue("Products list should be visible", productPage.isProductsListVisible());
    }

    @When("the user clicks the View Product button for the first product")
    public void theUserClicksTheViewProductButtonForTheFirstProduct() {
        productPage.clickFirstViewProduct();
    }

    @Then("the user should be landed on the product detail page")
    public void theUserShouldBeLandedOnTheProductDetailPage() {
        Assert.assertTrue("User should be landed on the product detail page", productPage.isProductDetailPageVisible());
    }

    @Then("the product detail information should be visible")
    public void theProductDetailInformationShouldBeVisible() {
        Assert.assertTrue("Product detail information should be visible", productPage.isProductDetailInfoVisible());
    }
}
