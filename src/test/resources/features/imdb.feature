@test
Feature: IMDB

  Scenario: User searches IMDB
    Given users opens IMDB home page page
    And user searches for "QA"
    When user clicks on first search title
    Then correct movie title is displayed
    And user scrolls to Top cast section
    And cast list contains more than 3 actors
    And user clicks actors with index 3 from top cast section
    And correct actor actor name is displayed