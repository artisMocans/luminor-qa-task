package com.luminor.qa.e2e.hooks;

import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.WebDriverRunner;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import io.cucumber.spring.CucumberContextConfiguration;
import io.qameta.allure.Allure;
import lombok.extern.slf4j.Slf4j;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.springframework.boot.test.context.SpringBootTest;

import java.io.ByteArrayInputStream;

@Slf4j
@SpringBootTest
@CucumberContextConfiguration
public class CucumberHooks {

	@Before
	public void setup(Scenario scenario) {
		log.info("Starting scenario: {}", scenario.getName());
	}

	@After
	public void tearDown(Scenario scenario) {
		if (scenario.isFailed()) {
			log.error("Scenario failed: {}", scenario.getName());
			captureScreenshot(scenario);
		}
		log.info("Closing browser afters scenario: {}", scenario.getName());
		Selenide.closeWebDriver();
	}

	private void captureScreenshot(Scenario scenario) {
		if (WebDriverRunner.hasWebDriverStarted()) {
			var screenshot = ((TakesScreenshot) WebDriverRunner.getWebDriver())
					.getScreenshotAs(OutputType.BYTES);

			scenario.attach(screenshot, "image/png", "Screenshot on failure");

			Allure.addAttachment("Screenshot on failure",
					new ByteArrayInputStream(screenshot));
		}
	}
}