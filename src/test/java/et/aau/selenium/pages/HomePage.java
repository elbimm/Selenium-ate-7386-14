package et.aau.selenium.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class HomePage {

    private static final String HOME_URL = "https://www.automationexercise.com/";

    private final WebDriver driver;
    private final WebDriverWait wait;

    private final By homeLogo = By.cssSelector("img[alt='Website for automation practice']");

    public HomePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    public HomePage open() {
        driver.get(HOME_URL);

        wait.until(ExpectedConditions.visibilityOfElementLocated(homeLogo));

        return this;
    }

    public boolean isLoaded() {
        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(homeLogo)).isDisplayed();
    }

    public ProductsPage goToProductsPage() {
        return new ProductsPage(driver).open();
    }
}