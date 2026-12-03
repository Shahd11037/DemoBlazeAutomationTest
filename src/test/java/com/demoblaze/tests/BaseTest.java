package com.demoblaze.tests;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;
import com.demoblaze.pages.BasePage;
import com.demoblaze.pages.HomePage;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.ITestResult;
import org.testng.annotations.*;
import org.testng.asserts.SoftAssert;

import java.awt.*;
import java.io.File;
import java.io.IOException;
import java.lang.reflect.Method;


import static utilities.utility.setUtilityDriver;

public class BaseTest {

    protected WebDriver driver;
    private static final String URL = "https://www.demoblaze.com/index.html";
    protected SoftAssert soft;
    protected BasePage basePage;
    protected HomePage homePage;

    public static ExtentReports extent;
    public ExtentTest test;

    @BeforeSuite
    public void setUpReport(){
        //setUp report HTML
        ExtentSparkReporter spark = new ExtentSparkReporter("reports/myReport.html");
        spark.config().setDocumentTitle("DemoBlaze Shop automation testing");
        //for dark mode
        spark.config().setTheme(Theme.DARK);

        extent = new ExtentReports();
        extent.attachReporter(spark);

        extent.setSystemInfo("Tester Name: ","Shahd");
        extent.setSystemInfo("Browser: ","Edge");
        extent.setSystemInfo("OS: ",System.getProperty("os.name"));

    }

    @BeforeClass
    public void setUp(){
        driver = new EdgeDriver();
        driver.manage().window().maximize();

        soft = new SoftAssert();
        basePage = new BasePage();
        basePage.setDriver(driver);
        setUtilityDriver();
        homePage = new HomePage();
    }

    @BeforeMethod
    public void goToUrl(Method method){
        test = extent.createTest(method.getName());
        test.info("Browser opened");
        driver.manage().deleteAllCookies();
        driver.get(URL);
        test.info("Browser navigated to website");
    }

    @AfterMethod
    public void close(ITestResult result){
        if(result.getStatus()== ITestResult.FAILURE){
            test.fail(result.getThrowable());
            //take a screenshot of the failed page
            String screenshot =((TakesScreenshot)driver).getScreenshotAs(OutputType.BASE64);
            test.addScreenCaptureFromBase64String(screenshot, "Failed screenshot");
        } else if (result.getStatus()== ITestResult.SUCCESS)
            test.pass("Test Passed!");
        else
            test.skip("Test is Blocked!");
    }

    @AfterClass
    public void tearDown(){
        soft.assertAll();
        driver.quit();
    }

    @AfterSuite
    public void closeReport() throws IOException {
        extent.flush();
        //open report after run
        File report = new File("reports/myReport.html");
        Desktop.getDesktop().browse(report.toURI());
    }
}
