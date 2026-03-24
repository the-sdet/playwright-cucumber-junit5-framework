package io.github.the_sdet.hooks;

import com.microsoft.playwright.Page;
import io.cucumber.java.*;
import io.github.the_sdet.logger.Log;

import java.util.HashSet;

import static io.github.the_sdet.cucumber.CucumberUtils.getFeatureNameFromScenario;
import static io.github.the_sdet.cucumber.CucumberUtils.setCurrentScenario;
import static io.github.the_sdet.factory.PlaywrightFactory.*;
import static io.github.the_sdet.util.ConfigReader.getPropertyValue;

public class Hook {
    static String featureName;
    static HashSet<String> features = new HashSet<>();

    @SuppressWarnings("unused")
    @BeforeAll
    public static void beforeAll() {
        Log.info("-----------------------------------------------------------------------------");
    }

    @SuppressWarnings("unused")
    @AfterAll
    public static void afterAll() {
        closePlaywright();

        String home = System.getProperty("user.dir");
        Log.info("------------------------------------------------------");
        Log.info("Reports Generated...");
        Log.info("------------------------------------------------------");
        Log.info("Cucumber: " + home + "\\testReports\\CucumberReport.html");
        Log.info("Time Line: " + home + "\\testReports\\timelineReport\\index.html");
        Log.info("Extent: " + home + "\\testReports\\ExtentReport.html");
        Log.info("Extent: " + home + "\\testReports\\ExtentReport.pdf");
        Log.info("Custom HTML Report: " + home + "\\testReports\\AutomationReport.html");
        Log.info("Test Complete!");
        Log.info("-----------------------------------------------------------------------------");
    }

    @Before
    public void beforeTest(Scenario scenario) {
        String currentFeatureName = getFeatureNameFromScenario(scenario, false);
        if (!features.contains(currentFeatureName)) {
            featureName = currentFeatureName;
            features.add(featureName);
            closePlaywright();
            Page page = initializePage();
            page.navigate(getPropertyValue(getPropertyValue("active.env") + ".url"));
        }
        setCurrentScenario(scenario);
    }

    @After
    public void afterTest(Scenario scenario) {
        Page activePage = getBrowserContext().pages().get(getBrowserContext().pages().size() - 1);
        if (getPropertyValue("screenshot.option").equals("only.fail")) {
            if (scenario.isFailed()) {
                Log.info("Scenario failed. Taking Screenshot.");
                scenario.attach(activePage.screenshot(new Page.ScreenshotOptions().setFullPage(true)), "image/png", "Attached Image");
            }
        } else if (getPropertyValue("screenshot.option").equals("only.pass")) {
            if (!scenario.isFailed()) {
                Log.info("Scenario passed. Taking Screenshot.");
                scenario.attach(activePage.screenshot(new Page.ScreenshotOptions().setFullPage(true)), "image/png", "Attached Image");
            }
        } else {
            Log.info("Taking Screenshot.");
            scenario.attach(activePage.screenshot(new Page.ScreenshotOptions().setFullPage(true)), "image/png", "Attached Image");
        }
    }
}