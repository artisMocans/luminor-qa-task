package com.luminor.qa.e2e.steps;

import com.luminor.qa.e2e.common.SharedStepContext;
import com.luminor.qa.e2e.pages.ActorPage;
import com.luminor.qa.e2e.pages.ImdbHomePage;
import com.luminor.qa.e2e.pages.MoviePage;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import lombok.RequiredArgsConstructor;
import org.assertj.core.api.Assertions;

@RequiredArgsConstructor
public class ImdbStepDefinitions {

	private final ActorPage actorPage;
	private final MoviePage moviePage;
	private final ImdbHomePage imdbHomePage;
	private final SharedStepContext sharedStepContext;

	@Given("users opens IMDB home page page")
	public void userOpensPage() {
		imdbHomePage.openImdbHomePage();
	}

	@And("user searches for {string}")
	public void userSearchesFor(String text) {
		imdbHomePage.searchFor(text);
		var firstTitle = imdbHomePage.getFirstTitle();
		sharedStepContext.setFirstTitle(firstTitle);
	}

	@And("user clicks on first search title")
	public void userClicksOnFirstSearchTitle() {
		imdbHomePage.clickFirstResult();
	}

	@Then("correct movie title is displayed")
	public void correctMovieTitleIsDisplayed() {
		moviePage.assertMovieTitle(sharedStepContext.getFirstTitle());
	}

	@And("user scrolls to Top cast section")
	public void userScrollsToTopCastSection() {
		moviePage.scrollToTopCastSection();
	}

	@And("cast list contains more than {int} actors")
	public void castListContainsMoreThanActors(int expectedCastListSize) {
		Assertions.assertThat(moviePage.isCastListLargerThan(expectedCastListSize)).isTrue();
	}

	@And("user clicks actors with index {int} from top cast section")
	public void clickIndexFromTopCastSection(int index) {
		var correctedIndex = index - 1;
		sharedStepContext.setActorName(moviePage.getActorNameAtIndex(correctedIndex));
		moviePage.clickIndexFromTopCastSection(correctedIndex);
	}

	@And("correct actor actor name is displayed")
	public void isActorNameDisplayed() {
		Assertions.assertThat(actorPage.isActorNameDisplayed(sharedStepContext.getActorName())).isTrue();
	}
}