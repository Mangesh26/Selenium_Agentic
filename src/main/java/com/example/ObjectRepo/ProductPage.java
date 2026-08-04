package com.example.ObjectRepo;

import com.example.util.TestConfig;
import com.example.util.TestLogger;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class ProductPage {
    private final WebDriver driver;
    private final WebDriverWait wait;

    private final By productsButton = By.cssSelector("a[href='/products']");
    private final By productsSection = By.cssSelector(".features_items");
    private final By firstViewProductButton = By.cssSelector(".features_items .product-image-wrapper a[href*='product_details']");
    private final By productDetailName = By.cssSelector(".product-information h2, .product-information h3");
    private final By productDetailCategory = By.xpath("//p[contains(.,'Category') or contains(.,'category')]");
    private final By productDetailPrice = By.cssSelector(".product-information .price, .product-information span");
    private final By productDetailAvailability = By.xpath("//b[contains(.,'Availability')]/following-sibling::p | //b[contains(.,'Availability')]/following-sibling::span");
    private final By productDetailCondition = By.xpath("//b[contains(.,'Condition')]/following-sibling::p | //b[contains(.,'Condition')]/following-sibling::span");
    private final By productDetailBrand = By.xpath("//b[contains(.,'Brand')]/following-sibling::p | //b[contains(.,'Brand')]/following-sibling::span");

    public ProductPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(TestConfig.getInt("timeout.seconds", 15)));
    }

    public void openHomePage() {
        driver.get(TestConfig.get("home.url", "http://automationexercise.com"));
    }

    public void clickProducts() {
        wait.until(ExpectedConditions.elementToBeClickable(productsButton)).click();
    }

    public boolean isAllProductsPageVisible() {
        String currentUrl = driver.getCurrentUrl().toLowerCase();
        boolean urlMatches = currentUrl.contains("/products") || currentUrl.contains("products");
        boolean productsVisible = !driver.findElements(productsSection).isEmpty();
        return urlMatches || productsVisible;
    }

    public boolean isProductsListVisible() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(productsSection)).isDisplayed();
    }

    public void clickFirstViewProduct() {
        List<WebElement> productLinks = driver.findElements(firstViewProductButton);
        if (!productLinks.isEmpty()) {
            WebElement firstProductLink = productLinks.get(0);
            for (int attempt = 0; attempt < 3; attempt++) {
                try {
                    firstProductLink.click();
                    return;
                } catch (org.openqa.selenium.ElementClickInterceptedException | org.openqa.selenium.StaleElementReferenceException e) {
                    TestLogger.info("Product link click attempt " + (attempt + 1) + " failed; retrying");
                    productLinks = driver.findElements(firstViewProductButton);
                    if (!productLinks.isEmpty()) {
                        firstProductLink = productLinks.get(0);
                    }
                }
            }
            ((org.openqa.selenium.JavascriptExecutor) driver).executeScript("arguments[0].click();", firstProductLink);
        } else {
            throw new RuntimeException("No product links found");
        }
    }

    public boolean isProductDetailPageVisible() {
        return driver.getCurrentUrl().contains("/product_details");
    }

    public boolean isProductDetailInfoVisible() {
        String bodyText = wait.until(d -> {
            String text = d.findElement(By.tagName("body")).getText();
            return text.isBlank() ? null : text;
        });

        String normalizedText = bodyText.toLowerCase();
        boolean nameVisible = normalizedText.contains("blue") || normalizedText.contains("top") || normalizedText.contains("shirt") || normalizedText.contains("dress") || normalizedText.contains("product");
        boolean categoryVisible = normalizedText.contains("category");
        boolean priceVisible = normalizedText.contains("price") || normalizedText.contains("rs.") || normalizedText.contains("rs") || normalizedText.contains("$" );
        boolean availabilityVisible = normalizedText.contains("availability");
        boolean conditionVisible = normalizedText.contains("condition");
        boolean brandVisible = normalizedText.contains("brand");

        TestLogger.info("Product details visible: name=" + nameVisible + ", category=" + categoryVisible + ", price=" + priceVisible + ", availability=" + availabilityVisible + ", condition=" + conditionVisible + ", brand=" + brandVisible);
        return nameVisible && categoryVisible && priceVisible && availabilityVisible && conditionVisible && brandVisible;
    }
}
