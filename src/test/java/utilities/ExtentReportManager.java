
package utilities;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.MediaEntityBuilder;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class ExtentReportManager implements ITestListener {

    public ExtentSparkReporter sparkReporter;
    public ExtentReports extent;
    public ExtentTest test;

    // Report initialization
    @Override
    public void onStart(ITestContext context) {

        sparkReporter = new ExtentSparkReporter(
                System.getProperty("user.dir") + "/Report1/MYReport.html");

        sparkReporter.config().setDocumentTitle("Automation Report");
        sparkReporter.config().setReportName("Functional Testing");
        sparkReporter.config().setTheme(Theme.STANDARD);

        extent = new ExtentReports();
        extent.attachReporter(sparkReporter);

        extent.setSystemInfo("Computer Name", "localhost");
        extent.setSystemInfo("Environment", "QA");
        extent.setSystemInfo("Tester Name", "Pavan");
        extent.setSystemInfo("OS", "Windows 10");
        extent.setSystemInfo("Browser name", "Chrome");
    }

    // Test passed
    @Override
    public void onTestSuccess(ITestResult result) {

        test = extent.createTest(result.getName());
        test.log(Status.PASS, "Test case PASSED: " + result.getName());
    }

    // Test failed + Screenshot
    @Override
    public void onTestFailure(ITestResult result) {

        test = extent.createTest(result.getName());

        test.log(Status.FAIL, "Test case FAILED: " + result.getName());

        test.log(Status.FAIL, "Failure reason: " + result.getThrowable());

        // Get WebDriver instance from test class
        Object driverObject = result.getTestClass()
                                    .getRealClass()
                                    .cast(result.getInstance());

        WebDriver driver = (WebDriver) result.getTestContext()
                                             .getAttribute("driver");

        if (driver == null) {
            test.warning("WebDriver not found. Screenshot could not be captured.");
            return;
        }

        try {

            // Capture screenshot
            File source = ((TakesScreenshot) driver)
                    .getScreenshotAs(OutputType.FILE);

            // Create screenshot folder
            String screenshotFolder = System.getProperty("user.dir")
                    + "/Screenshots/";

            Path folderPath = Paths.get(screenshotFolder);
            Files.createDirectories(folderPath);

            // Generate unique screenshot name
            String timestamp = new SimpleDateFormat("yyyyMMdd_HHmmss")
                    .format(new Date());

            String screenshotName = result.getName() + "_" + timestamp + ".png";

            Path destination = folderPath.resolve(screenshotName);

            Files.copy(source.toPath(), destination);

            // Attach screenshot to Extent Report
            test.fail("Screenshot of failed test:",
                    MediaEntityBuilder
                    .createScreenCaptureFromPath(destination.toString())
                    .build());

        } catch (IOException e) {

            test.fail("Unable to capture screenshot: " + e.getMessage());
        }
    }

    // Test skipped
    @Override
    public void onTestSkipped(ITestResult result) {

        test = extent.createTest(result.getName());

        test.log(Status.SKIP, "Test case SKIPPED: " + result.getName());

        test.log(Status.SKIP, "Skip reason: " + result.getThrowable());
    }

    // Generate report
    @Override
    public void onFinish(ITestContext context) {

        extent.flush();
    }
}
