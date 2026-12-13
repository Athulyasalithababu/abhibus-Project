package testpkg;

import java.io.IOException;

import org.testng.Assert;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

import basepkg.BaseClass;
import pagepkg.HomePage;
import utilpkg.Excelutility;

public class AbhiBusTest extends BaseClass {


    ExtentSparkReporter reporter;
    ExtentReports extent;
    ExtentTest test;

    @BeforeTest
    public void reportSetup() {
        reporter = new ExtentSparkReporter("./Reports/abhibus.html");
        reporter.config().setDocumentTitle("AbhiBus Automation Report");
        reporter.config().setReportName("Bus Search Test");
        reporter.config().setTheme(Theme.DARK);

        extent = new ExtentReports();
        extent.attachReporter(reporter);
        extent.setSystemInfo("tester name", "Athulya");
        extent.setSystemInfo("browser name", "chrome");
    }

    @DataProvider(name = "busData")
    public Object[][] getData() throws IOException {
        return Excelutility.getTestData(
                "C:\\Users\\roshithpk\\Desktop\\LUMINAR\\SELENIUM\\Book6.xlsx",
                "Sheet1");
    }

    @Test(dataProvider = "busData")
    public void busSearchTest(String from, String to) {

        test = extent.createTest("AbhiBus search - " + from + " to " + to);

        HomePage home = new HomePage(driver);

        // 1. Title
        test.log(Status.INFO, "Title is: " + home.getTitle());

        // 2. From
        home.enterFrom(from);
        test.log(Status.INFO, "From entered: " + from);

        // 3. To
        home.enterTo(to);
        test.log(Status.INFO, "To entered: " + to);

        // 4. Date
        home.selectTomorrow();
        test.log(Status.INFO, "Tomorrow date selected");

        // 5. Search
        home.clickSearch();
        test.log(Status.INFO, "Search clicked");

        // 6. Verify URL
        Assert.assertTrue(driver.getCurrentUrl().contains("abhibus"));
        test.log(Status.INFO, "URL verified");
    }

    @AfterMethod
    public void logResult(ITestResult result) {
        if (result.getStatus() == ITestResult.FAILURE) {
            test.log(Status.FAIL, "Test case failed: " + result.getName());
            test.log(Status.FAIL, "Reason: " + result.getThrowable());
        } else if (result.getStatus() == ITestResult.SKIP) {
            test.log(Status.SKIP, "Test case skipped: " + result.getName());
        } else if (result.getStatus() == ITestResult.SUCCESS) {
            test.log(Status.PASS, "Test case passed: " + result.getName());
        }
    }

    @AfterTest
    public void reportFlush() {
        extent.flush();
    }
}
