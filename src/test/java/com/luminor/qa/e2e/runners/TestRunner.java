package com.luminor.qa.e2e.runners;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
@CucumberOptions(
		features = "classpath:features",
		glue = {"com.luminor.qa.e2e.steps", "com.luminor.qa.e2e.hooks"},
		tags = "@test",
		plugin = {
				"pretty",
				"html:build/reports/cucumber/cucumber-report.html",
				"json:build/reports/cucumber/cucumber.json",
				"io.qameta.allure.cucumber7jvm.AllureCucumber7Jvm"
		},
		monochrome = true
)
public class TestRunner extends AbstractTestNGCucumberTests {

	@Override
	@org.testng.annotations.DataProvider(parallel = false)
	public Object[][] scenarios() {
		return super.scenarios();
	}

	@Override
	@org.testng.annotations.Test(dataProvider = "scenarios")
	public void runScenario(io.cucumber.testng.PickleWrapper pickleWrapper, io.cucumber.testng.FeatureWrapper featureWrapper) {
		super.runScenario(pickleWrapper, featureWrapper);
	}
}