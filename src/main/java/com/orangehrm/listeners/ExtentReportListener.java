package com.orangehrm.listeners;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;
import com.orangehrm.config.ConfigReader;
import com.orangehrm.utils.ScreenshotUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;


public class ExtentReportListener implements ITestListener {

    private static final Logger log = LogManager.getLogger(ExtentReportListener.class);

    private static ExtentReports extent;

    private static final ThreadLocal<ExtentTest> testNode = new ThreadLocal<>();

    @Override
    public void onStart(ITestContext context) {
        String reportPath = ConfigReader.getInstance().getReportPath();

        ExtentSparkReporter spark = new ExtentSparkReporter(reportPath);
        spark.config().setTheme(Theme.DARK);
        spark.config().setDocumentTitle("OrangeHRM Automation Report");
        spark.config().setReportName("Selenium Test Suite — OrangeHRM");
        spark.config().setTimeStampFormat("dd MMM yyyy HH:mm:ss");

        extent = new ExtentReports();
        extent.attachReporter(spark);
        extent.setSystemInfo("Application", "OrangeHRM Demo");
        extent.setSystemInfo("Environment", ConfigReader.getInstance().get("env"));
        extent.setSystemInfo("Browser",     ConfigReader.getInstance().getBrowser());
        extent.setSystemInfo("Base URL",    ConfigReader.getInstance().getBaseUrl());
        extent.setSystemInfo("OS",          System.getProperty("os.name"));
        extent.setSystemInfo("Java",        System.getProperty("java.version"));

        log.info("ExtentReports initialised. Report path: {}", reportPath);
    }

    @Override
    public void onFinish(ITestContext context) {
        if (extent != null) {
            extent.flush();
            log.info("ExtentReports flushed. Report generated.");
        }
    }

    @Override
    public void onTestStart(ITestResult result) {
        String testName = result.getMethod().getMethodName();
        String className = result.getTestClass().getRealClass().getSimpleName();

        ExtentTest test = extent
                .createTest(className + " — " + testName)
                .assignCategory(getGroups(result))
                .assignDevice(ConfigReader.getInstance().getBrowser());

        testNode.set(test);
        log.info("TEST STARTED: {}", testName);
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        testNode.get().log(Status.PASS, "✅ Test Passed");
        log.info("TEST PASSED: {}", result.getMethod().getMethodName());
    }

    @Override
    public void onTestFailure(ITestResult result) {
        String testName = result.getMethod().getMethodName();
        log.error("TEST FAILED: {} — {}", testName, result.getThrowable().getMessage());

        ExtentTest test = testNode.get();
        test.log(Status.FAIL, "❌ Test Failed: " + result.getThrowable().getMessage());
        test.fail(result.getThrowable());

        try {
            String screenshotPath = ScreenshotUtils.capture(testName);
            if (!screenshotPath.isEmpty()) {
                test.addScreenCaptureFromPath(screenshotPath, "Failure Screenshot");
            }
        } catch (Exception e) {
            log.warn("Could not attach screenshot: {}", e.getMessage());
        }
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        testNode.get().log(Status.SKIP, "⚠️ Test Skipped: "
                + result.getThrowable().getMessage());
        log.warn("TEST SKIPPED: {}", result.getMethod().getMethodName());
    }


    public static void log(Status status, String message) {
        if (testNode.get() != null) {
            testNode.get().log(status, message);
        }
    }

    public static void logInfo(String message) {
        log(Status.INFO, message);
    }

    private String[] getGroups(ITestResult result) {
        String[] groups = result.getMethod().getGroups();
        return (groups.length > 0) ? groups : new String[]{"ungrouped"};
    }
}
