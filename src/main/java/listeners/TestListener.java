package listeners;

import org.testng.ITestListener;
import org.testng.ITestResult;
import utils.ScreenshotUtils;
import driver.DriverFactory;

public class TestListener implements ITestListener {

    @Override
    public void onTestStart(ITestResult result) {
        System.out.println("Test started: " + result.getName());
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        System.out.println("Test passed: " + result.getName());
    }

    @Override
    public void onTestFailure(ITestResult result) {
        try {
            if (driver.DriverFactory.getDriver() != null) {
                ScreenshotUtils.captureScreenshot();
                System.out.println("Screenshot captured for failed test: " + result.getName());
            } else {
                System.out.println("Driver is null; skipping screenshot for failed test: " + result.getName());
            }
        } catch (Exception e) {
            System.err.println("Failed to capture screenshot for " + result.getName() + ": " + e.getMessage());
        }
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        System.out.println("Test skipped: " + result.getName());
    }
}
