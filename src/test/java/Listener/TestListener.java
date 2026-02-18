package Listener;

import org.openqa.selenium.WebDriver;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import utilities.screenshot;

public class TestListener implements ITestListener {

    // Use ThreadLocal for parallel safety (optional)
    public static ThreadLocal<WebDriver> driver = new ThreadLocal<>();

    @Override
    public void onTestStart(ITestResult result) {
        System.out.println("Test Started: " + result.getName());
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        System.out.println("Test Passed: " + result.getName());
    }

    @Override
    public void onTestFailure(ITestResult result) {
        System.out.println("Test Failed: " + result.getName());

        try {
            WebDriver webDriver = (WebDriver) result.getTestContext().getAttribute("driver");
            if (webDriver != null) {
                String path = screenshot.takeScreenshot(webDriver, result.getName());
                System.out.println("Screenshot saved at: " + path);
            }
        } catch (Exception e) {
            System.out.println("Error during screenshot capture: " + e.getMessage());
        }
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        System.out.println("Test Skipped: " + result.getName());
    }

    @Override
    public void onStart(ITestContext context) {
        System.out.println("Suite Started: " + context.getName());
    }

    @Override
    public void onFinish(ITestContext context) {
        System.out.println("Suite Finished: " + context.getName());
    }
}  