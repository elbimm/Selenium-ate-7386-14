package et.aau.selenium.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class ProductsPage {

    private static final String PRODUCTS_URL = "https://www.automationexercise.com/products";

    private final WebDriver driver;
    private final WebDriverWait wait;

    /*
     * Locator strategy 1: By.id
     */
    private final By searchInput = By.id("search_product");
    private final By searchButton = By.id("submit_search");

    /*
     * Locator strategy 2: By.cssSelector
     */
    private final By productCards = By.cssSelector("div.productinfo.text-center");

    /*
     * This is not a positional XPath.
     * It locates the heading by its actual visible text.
     */
    private final By searchedProductsHeading = By.xpath("//h2[normalize-space()='Searched Products']");

    public ProductsPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    public ProductsPage open() {
        driver.get(PRODUCTS_URL);

        wait.until(ExpectedConditions.urlContains("/products"));

        wait.until(
                ExpectedConditions.visibilityOfElementLocated(searchInput));

        return this;
    }

    public boolean isLoaded() {
        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(searchInput)).isDisplayed();
    }

    public ProductsPage searchFor(String searchTerm) {
        WebElement input = wait.until(
                ExpectedConditions.elementToBeClickable(searchInput));

        input.clear();
        input.sendKeys(searchTerm);

        wait.until(
                ExpectedConditions.elementToBeClickable(searchButton)).click();

        /*
         * T5 Explicit wait:
         * Selenium waits until the page changes to the searched-results state.
         */
        wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        searchedProductsHeading));

        return this;
    }

    public boolean isSearchResultsHeadingVisible() {
        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        searchedProductsHeading))
                .isDisplayed();
    }

    public int getVisibleProductCount() {
        List<WebElement> products = driver.findElements(productCards);

        return (int) products.stream()
                .filter(WebElement::isDisplayed)
                .count();
    }

    public boolean containsProduct(String expectedProductName) {
        List<WebElement> products = driver.findElements(productCards);

        return products.stream()
                .filter(WebElement::isDisplayed)
                .map(product -> product.getText().trim())
                .anyMatch(productText -> productText.toLowerCase()
                        .contains(expectedProductName.toLowerCase()));
    }
}