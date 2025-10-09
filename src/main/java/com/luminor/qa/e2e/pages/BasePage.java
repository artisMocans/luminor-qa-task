package com.luminor.qa.e2e.pages;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;
import com.luminor.qa.e2e.config.SelenideConfig;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.time.Duration;
import java.util.Objects;

import static com.codeborne.selenide.Selenide.executeJavaScript;

@Slf4j
@Component
@RequiredArgsConstructor
public class BasePage {

	private final SelenideConfig selenideConfig;

	void waitForPageLoad() {
		Selenide.Wait().withTimeout(Duration.ofSeconds(selenideConfig.getPageLoadTimeout()))
				.until(_ -> Objects.equals(executeJavaScript("return document.readyState"), "complete"));
		log.info("Page loaded successfully");
	}

	public void waitForElement(SelenideElement element) {
		element.shouldBe(Condition.visible, Duration.ofSeconds(selenideConfig.getTimeout()));
	}
}