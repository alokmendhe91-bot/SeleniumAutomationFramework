package reportGenerationpack;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.ITestContext;
import org.testng.annotations.*;

public class TestLoginN_Report {

    WebDriver driver;
    WebDriverWait wait;

    @BeforeClass
    public void setup(ITestContext context) {

        driver = new ChromeDriver();

        // Pass WebDriver to TestNG Listener
        context.setAttribute("driver", driver);

        wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        driver.manage().window().maximize();

        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
    }

    @Test
    public void logintest() {  // PASS

        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//input[@placeholder='Username']")))
                .sendKeys("Admin");

        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//input[@placeholder='Password']")))
                .sendKeys("admin123");

        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//button[@type='submit']")))
                .click();
    }

    @Test(dependsOnMethods = {"logintest"})
    public void Dashboard() {  // FAIL intentionally

        Assert.assertTrue(
                wait.until(ExpectedConditions.urlContains("Dashboard")),
                "Dashboard URL not found"
        );
    }

    @Test(dependsOnMethods = {"Dashboard"})
    public void Search() {  // SKIPPED

        System.out.println("Search Test Executed");
    }

    @AfterClass
    public void teardown() {

        if (driver != null) {
            driver.quit();
        }
    }
}
