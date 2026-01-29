package com.interview.framework.base;

import java.lang.reflect.Method;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.ITestResult;
import org.testng.annotations.*;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.interview.framework.utils.ConfigReader;
import com.interview.framework.utils.DriverFactory;
import com.interview.framework.utils.ExtentManager;
import com.interview.framework.utils.ScreenshotUtil;

import io.github.bonigarcia.wdm.WebDriverManager;

public class BaseTest {

    protected Properties prop;
    protected ExtentReports extent;
    protected ExtentTest test;

    @BeforeSuite(alwaysRun = true)
    public void startReport() {
        extent = ExtentManager.setupReport();
        if (extent == null) {
            throw new RuntimeException("ExtentReports initialization failed");
        }
    }

    @BeforeMethod(alwaysRun = true)
    public void setup(Method method) {

        prop = ConfigReader.loadConfig();

        // ✅ ALWAYS create ExtentTest before test execution
        test = extent.createTest(method.getName());

        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();

        DriverFactory.setDriver(driver);
        DriverFactory.getDriver().manage().window().maximize();
        DriverFactory.getDriver().get(prop.getProperty("url"));
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown(ITestResult result) {

        try {
            if (result.getStatus() == ITestResult.FAILURE && test != null) {
                String path = ScreenshotUtil.takeScreenshot(
                        DriverFactory.getDriver(),
                        result.getName()
                );
                test.fail(result.getThrowable());
                test.addScreenCaptureFromPath(path);
            } else if (result.getStatus() == ITestResult.SUCCESS && test != null) {
                test.pass("Test passed");
            }
        } catch (Exception e) {
            e.printStackTrace(); // teardown must never fail the build
        } finally {
            if (DriverFactory.getDriver() != null) {
                DriverFactory.getDriver().quit();
                DriverFactory.removeDriver();
            }
        }
    }

    @AfterSuite(alwaysRun = true)
    public void closeReport() {
        if (extent != null) {
            extent.flush();
        }
    }
}
