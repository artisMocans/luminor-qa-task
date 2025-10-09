package com.luminor.qa.e2e.pages;

import com.codeborne.selenide.SelenideElement;
import com.luminor.qa.e2e.config.SelenideConfig;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import static com.codeborne.selenide.Selenide.$;

@Slf4j
@Component
public class ActorPage extends BasePage {

	private final SelenideElement actorName = $("[data-testid='hero__pageTitle']");

	public ActorPage(SelenideConfig selenideConfig) {
		super(selenideConfig);
	}

	public boolean isActorNameDisplayed(String expectedName) {
		waitForElement(actorName);
		log.info("Asserting that actor name: {}, matches expected actor name: {}", actorName.getText(), expectedName);
		return actorName.getText().equals(expectedName);
	}
}