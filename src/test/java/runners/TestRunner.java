package runners;

import org.junit.runner.RunWith;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;


@SuppressWarnings("deprecation")
@RunWith(Cucumber.class)
@CucumberOptions(
features = "src\\test\\resources\\features\\crm.feature",
glue = "stepdefinitions",
monochrome = true,
dryRun = false,
plugin = {"pretty", "html:target/cucumber_report.html"})

public class TestRunner {
}
