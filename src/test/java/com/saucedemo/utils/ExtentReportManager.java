package com.saucedemo.utils;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

import java.io.File;

public class ExtentReportManager {

    private static ExtentReports extent;

    public static synchronized ExtentReports getReport() {

        if (extent == null) {

            new File("reports").mkdirs();

            String reportPath = System.getProperty("user.dir")
                    + "/reports/ExtentReport.html";

            ExtentSparkReporter sparkReporter =
                    new ExtentSparkReporter(reportPath);

            sparkReporter.config().setDocumentTitle(
                    "Sauce Demo Automation Report");

            sparkReporter.config().setReportName(
                    "Sauce Demo - E2E Test Execution");

            sparkReporter.config().setTheme(Theme.STANDARD);

            extent = new ExtentReports();

            extent.attachReporter(sparkReporter);

            extent.setSystemInfo("Application", "Sauce Demo");
            extent.setSystemInfo("Environment", "Demo");
            extent.setSystemInfo("Browser", "Google Chrome");
            extent.setSystemInfo("Framework", "Selenium + TestNG");

            extent.setSystemInfo("Operating System",
                    System.getProperty("os.name"));

            extent.setSystemInfo("Java Version",
                    System.getProperty("java.version"));
        }

        return extent;
    }
}