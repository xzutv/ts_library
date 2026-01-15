package se.yrgo.integrations;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.WebDriver;
import se.yrgo.integrations.pages.SearchPage;
import se.yrgo.integrations.pages.StartPage;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class SearchStepDefinitions {

    @When("the user navigates to the book search.")
    public void the_user_navigates_to_the_book_search() {
        WebDriver driver = GeneralStepDefinitions.getDriver();

        StartPage startPage = new StartPage(driver);
        startPage.clickFindBookButton();
    }

    @Then("they can see the search form.")
    public void they_can_see_the_search_form() {
        WebDriver driver = GeneralStepDefinitions.getDriver();

        SearchPage searchPage = new SearchPage(driver);
        assertTrue(searchPage.isSearchFormDisplayed(), "Search form should be visible");
    }

    @When("the user searches for title {string}.")
    public void the_user_searches_for_title(String title) {
        WebDriver driver = GeneralStepDefinitions.getDriver();

        SearchPage searchPage = new SearchPage(driver);
        searchPage.searchByTitle(title);
    }

    @Then("they should see {string} in the results.")
    public void they_should_see_in_the_results(String bookTitle) {
        WebDriver driver = GeneralStepDefinitions.getDriver();

        SearchPage searchPage = new SearchPage(driver);
        assertTrue(searchPage.isBookInResults(bookTitle),
                "Book '" + bookTitle + "' should be in the search results");
    }

    @When("the user searches for author {string}.")
    public void the_user_searches_for_author(String author) {
        WebDriver driver = GeneralStepDefinitions.getDriver();

        SearchPage searchPage = new SearchPage(driver);
        searchPage.searchByAuthor(author);
    }

    @Then("they should see at least {int} books in the results.")
    public void they_should_see_at_least_books_in_the_results(Integer expectedCount) {
        WebDriver driver = GeneralStepDefinitions.getDriver();

        SearchPage searchPage = new SearchPage(driver);
        int actualCount = searchPage.getNumberOfResults();
        assertTrue(actualCount >= expectedCount,
                "Expected at least " + expectedCount + " books, but found " + actualCount);
    }
}