package com.saucedemo.utils;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.MediaEntityBuilder;

import com.saucedemo.base.BaseTest;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import org.testng.ITestListener;
import org.testng.ITestResult;
import org.testng.ISuite;
import org.testng.ISuiteListener;

public class ExtentReportListener
        implements ITestListener, ISuiteListener {

    private static final ExtentReports extent =
            ExtentReportManager.getReport();

    private static final ThreadLocal<ExtentTest> test =
            new ThreadLocal<>();

    @Override
    public void onTestStart(ITestResult result) {

        ExtentTest extentTest = extent.createTest(
                result.getMethod().getMethodName(),
                result.getMethod().getDescription());

        test.set(extentTest);

        extentTest.assignCategory(
                result.getTestClass().getRealClass().getSimpleName());

        for (String group : result.getMethod().getGroups()) {
            extentTest.assignCategory(group);
        }

        extentTest.info("Test execution started");
    }

    @Override
    public void onTestSuccess(ITestResult result) {

        if (test.get() != null) {
            test.get().pass("Test executed successfully");
        }

        test.remove();
    }

    @Override
    public void onTestFailure(ITestResult result) {

        ExtentTest extentTest = test.get();

        if (extentTest == null) {
            extentTest = extent.createTest(result.getName());
        }

        extentTest.fail(result.getThrowable());

        try {

            Object instance = result.getInstance();

            if (instance instanceof BaseTest) {

                WebDriver driver =
                        ((BaseTest) instance).getDriver();

                if (driver != null) {

                    extentTest.info("Failure URL: "
                            + driver.getCurrentUrl());

                    String screenshot =
                            ((TakesScreenshot) driver)
                                    .getScreenshotAs(OutputType.BASE64);

                    extentTest.fail(
                            "Screenshot captured at failure",
                            MediaEntityBuilder
                                    .createScreenCaptureFromBase64String(
                                            screenshot)
                                    .build());
                }
            }

        } catch (Exception e) {

            extentTest.warning(
                    "Screenshot capture failed: " + e.getMessage());
        }

        test.remove();
    }

    @Override
    public void onTestSkipped(ITestResult result) {

        ExtentTest extentTest = test.get();

        if (extentTest == null) {
            extentTest = extent.createTest(result.getName());
        }

        if (result.getThrowable() != null) {
            extentTest.skip(result.getThrowable());
        } else {
            extentTest.skip("Test execution skipped");
        }

        test.remove();
    }

    @Override
    public void onFinish(ISuite suite) {

        extent.flush();
    }

    public static void logInfo(String message) {

        if (test.get() != null) {
            test.get().info(message);
        }
    }

    public static void logPass(String message) {

        if (test.get() != null) {
            test.get().pass(message);
        }
    }
}