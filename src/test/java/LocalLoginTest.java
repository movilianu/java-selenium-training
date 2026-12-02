import java.net.URL;
import java.time.Duration;
import java.util.Objects;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import static org.junit.Assert.assertTrue;

public class LocalLoginTest {
    private WebDriver driver;
    private WebDriverWait wait;

    @Before
    public void openDemoForm() {
        URL fixture = Objects.requireNonNull(getClass().getResource("/sample-login.html"));
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--headless=new");
        driver = new ChromeDriver(options);
        wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        driver.get(fixture.toExternalForm());
    }

    @Test
    public void welcomesAnAlias() {
        driver.findElement(By.id("alias")).sendKeys("Sample Finch");
        driver.findElement(By.id("submit")).click();
        assertTrue(wait.until(ExpectedConditions.textToBePresentInElementLocated(
            By.id("result"), "Welcome, Sample Finch")));
    }

    @Test
    public void asksForAnAliasWhenEmpty() {
        driver.findElement(By.id("submit")).click();
        assertTrue(wait.until(ExpectedConditions.textToBePresentInElementLocated(
            By.id("result"), "Enter a demo alias")));
    }

    @After
    public void closeBrowser() {
        if (driver != null) {
            driver.quit();
        }
    }
}
