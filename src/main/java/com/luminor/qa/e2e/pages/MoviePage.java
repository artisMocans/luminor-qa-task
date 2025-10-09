package com.luminor.qa.e2e.pages;

import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.SelenideElement;
import com.luminor.qa.e2e.config.SelenideConfig;
import lombok.extern.slf4j.Slf4j;
import org.assertj.core.api.Assertions;
import org.springframework.stereotype.Component;

import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.$$;

@Slf4j
@Component
public class MoviePage extends BasePage {

	private final SelenideElement movieTitle = $(".hero__primary-text");
	private final ElementsCollection castList = $$("[data-testid='title-cast-item']");
	private final SelenideElement topCastSection = $("[data-testid='title-cast']");

	public MoviePage(SelenideConfig selenideConfig) {
		super(selenideConfig);
	}

	public void assertMovieTitle(String expectedTitle) {
		waitForElement(movieTitle);
		log.info("Asserting that movie title: {}, matches expected movie title: {}", movieTitle.getText(), expectedTitle);
		Assertions.assertThat(movieTitle.getText()).isEqualTo(expectedTitle);
	}

	public void scrollToTopCastSection() {
		topCastSection.scrollTo();
	}

	public boolean isCastListLargerThan(int expectedSize) {
		log.info("Asserting that cast list size: {}, is larger than expected size: {}", castList.size(), expectedSize);
		return castList.size() > expectedSize;
	}

	public String getActorNameAtIndex(int index) {
		var actorBlock = castList.get(index);
		var actorName = actorBlock.$("[data-testid='title-cast-item__actor']");
		log.info("Returning actor name: {}", actorName.getText());
		return actorName.getText();
	}

	public void clickIndexFromTopCastSection(int index) {
		var actor = castList.get(index);
		log.info("Clicking actor: {} from top cast section", actor.getText());
		actor.$(".ipc-avatar").click();
	}
}