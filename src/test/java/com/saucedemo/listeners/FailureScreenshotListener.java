package com.saucedemo.listeners;

import io.qameta.allure.Allure;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.testng.ITestListener;
import org.testng.ITestResult;

import java.io.ByteArrayInputStream;

public class FailureScreenshotListener implements ITestListener {
    @Override
    public void onTestFailure(ITestResult result)
    {
        Object instance = result.getInstance();
        try {
            var field = instance.getClass().getSuperclass().getDeclaredField("driver");
            field.setAccessible(true);
            WebDriver driver = (WebDriver) field.get(instance);
            if (driver != null) {
                byte[] screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
                Allure.addAttachment("Failure screenshot", "image/png", new ByteArrayInputStream(screenshot), ".png");
                Allure.addAttachment("Current URL", driver.getCurrentUrl());
            }
        } catch (Exception ignored) {
            // Preserve the original test failure if evidence collection is unavailable.
        }
    }
}
