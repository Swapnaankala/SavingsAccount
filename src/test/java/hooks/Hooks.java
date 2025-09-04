package hooks;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import base.DriverFactory;
import io.cucumber.java.*;
import reports.ExtentReportManager;
import java.io.File;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

public class Hooks {

    private static ExtentReports extent;
    private static ExtentTest scenarioTest;

    @BeforeAll
    public static void before_all() {
        extent = ExtentReportManager.getInstance();
    }
    @Before
    public void beforeScenario(Scenario scenario) {
        // ✅ Initialize driver here
        DriverFactory.initDriver("chrome");

        scenarioTest = extent.createTest(scenario.getName());
    }
    @AfterStep
    public void afterStep(Scenario scenario) {
        try {
            if (DriverFactory.getDriver() != null) {
                File srcFile = ((TakesScreenshot) DriverFactory.getDriver()).getScreenshotAs(OutputType.FILE);

                String screenshotPath = System.getProperty("user.dir") + "/test-output/screenshots/"
                        + scenario.getName().replaceAll(" ", "_") + ".png";

                File destFile = new File(screenshotPath);
                FileUtils.copyFile(srcFile, destFile);

                byte[] screenshotBytes = ((TakesScreenshot) DriverFactory.getDriver()).getScreenshotAs(OutputType.BYTES);
                scenario.attach(screenshotBytes, "image/png", scenario.getName());

                if (scenario.isFailed()) {
                    scenarioTest.log(Status.FAIL, "Step failed: " + scenario.getName())
                            .addScreenCaptureFromPath(screenshotPath);
                } else {
                    scenarioTest.log(Status.PASS, "Step passed: " + scenario.getName())
                            .addScreenCaptureFromPath(screenshotPath);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    @After
    public void afterScenario(Scenario scenario) {
        if (scenario.isFailed()) {
            scenarioTest.log(Status.FAIL, "Scenario failed: " + scenario.getName());
        } else {
            scenarioTest.log(Status.PASS, "Scenario passed: " + scenario.getName());
        }
        DriverFactory.quitDriver(); // ✅ Quit browser here
    }
    @AfterAll
    public static void after_all() {
        extent.flush();
    }
}
