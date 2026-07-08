package utils;

import java.io.IOException;

import com.aventstack.extentreports.*;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class ExtentManager {
    static ExtentReports extent;

    public static ExtentReports getReport() throws IOException {
        if (extent == null) {
            // Attach HTML reporter
            ExtentSparkReporter reporter = new ExtentSparkReporter("extent.html");

            // Load external XML config
            reporter.loadXMLConfig("extent-config.xml");

            // Optional: override settings programmatically
            reporter.config().setTheme(Theme.DARK);
            reporter.config().setDocumentTitle("Automation Report");
            reporter.config().setReportName("Yatra Login Automation");

            extent = new ExtentReports();
            extent.attachReporter(reporter);
        }
        return extent;
    }
}