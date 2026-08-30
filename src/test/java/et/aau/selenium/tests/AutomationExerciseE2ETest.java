package et.aau.selenium.tests;

import et.aau.selenium.pages.HomePage;
import et.aau.selenium.pages.ProductsPage;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import java.time.Duration;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class AutomationExerciseE2ETest {

    private WebDriver driver;

    @BeforeEach
    void setUp() {
        ChromeOptions options = new ChromeOptions();

        options.addArguments("--start-maximized");
        options.addArguments("--disable-notifications");

        /*
         * Uncomment only if you want headless mode.
         *
         * options.addArguments("--headless=new");
         */

        driver = new ChromeDriver(options);

        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(45));
        driver.manage().timeouts().implicitlyWait(Duration.ZERO);
    }

    @AfterEach
    void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    @Test
    @DisplayName("T1: Homepage smoke test")
    void homePageSmokeTest() {
        HomePage homePage = new HomePage(driver);

        homePage.open();

        assertTrue(
                homePage.isLoaded(),
                "The homepage logo should be visible.");

        assertEquals(
                "Automation Exercise",
                driver.getTitle(),
                "The page title should be Automation Exercise.");
    }

    @Test
    @DisplayName("T3: Search for an existing product")
    void searchForExistingProductShouldShowResult() {
        HomePage homePage = new HomePage(driver);

        ProductsPage productsPage = homePage
                .open()
                .goToProductsPage();

        assertTrue(
                productsPage.isLoaded(),
                "The Products page search field should be visible.");

        productsPage.searchFor("Blue Top");

        assertTrue(
                productsPage.isSearchResultsHeadingVisible(),
                "The Searched Products heading should appear.");

        assertTrue(
                productsPage.containsProduct("Blue Top"),
                "Blue Top should be visible in the search results.");
    }

    @Test
    @DisplayName("T4: Search for an invalid product")
    void searchForInvalidProductShouldShowNoResults() {
        HomePage homePage = new HomePage(driver);

        ProductsPage productsPage = homePage
                .open()
                .goToProductsPage();

        assertTrue(productsPage.isLoaded());

        productsPage.searchFor("ATE738614_INVALID_PRODUCT_999");

        assertTrue(
                productsPage.isSearchResultsHeadingVisible(),
                "The Searched Products heading should appear.");

        assertEquals(
                0,
                productsPage.getVisibleProductCount(),
                "A non-existing product should return zero visible product cards.");
    }

    @ParameterizedTest(name = "T6: Search input \"{0}\" should return results = {1}")
    @CsvSource({
            "Blue Top, true",
            "Dress, true",
            "ATE738614_NO_SUCH_PRODUCT_999, false"
    })
    @DisplayName("T6: Search equivalence partitioning")
    void productSearchEquivalencePartitions(
            String searchTerm,
            boolean expectedResultExists) {
        HomePage homePage = new HomePage(driver);

        ProductsPage productsPage = homePage
                .open()
                .goToProductsPage();

        assertTrue(
                productsPage.isLoaded(),
                "The Products page should load before the search begins.");

        productsPage.searchFor(searchTerm);

        boolean actualResultExists = productsPage.getVisibleProductCount() > 0;

        assertEquals(
                expectedResultExists,
                actualResultExists,
                "The product-search result did not match the expected partition.");
    }
}