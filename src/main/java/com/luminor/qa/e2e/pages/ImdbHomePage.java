package com.luminor.qa.e2e.pages;


import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.SelenideElement;
import com.luminor.qa.e2e.config.EndpointProperties;
import com.luminor.qa.e2e.config.SelenideConfig;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.open;

@Slf4j
@Component
public class ImdbHomePage extends BasePage {

	private final EndpointProperties endpointProperties;

	private final SelenideElement searchInput = $("#suggestion-search");
	private final SelenideElement searchDropDown = $("ul[role='listbox']");
	private final ElementsCollection searchResults = searchDropDown.$$(".searchResult__constTitle");

	public ImdbHomePage(SelenideConfig selenideConfig, EndpointProperties endpointProperties) {
		super(selenideConfig);
		this.endpointProperties = endpointProperties;
	}

	public void openImdbHomePage() {
		var baseUrl = endpointProperties.getBaseUrl();
		log.info("Opening Imdb home page: {}", baseUrl);
		open(baseUrl);
		waitForPageLoad();
	}

	public String getFirstTitle() {
		waitForElement(searchDropDown);

		/*
		* Set as index: 1 because first entry when searching for "QA" was a guide and not a movie
		* */
		var firstTitle = searchResults.get(1).getText();
		log.info("First title: {}", firstTitle);
		return firstTitle;
	}

	public void searchFor(String text) {
		log.info("Searching for: {}", text);
		waitForElement(searchInput);
		searchInput.setValue(text);
	}

	public void clickFirstResult() {
		log.info("Clicking on first result");
		searchResults.get(1).click();
	}
}