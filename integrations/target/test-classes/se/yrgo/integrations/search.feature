Feature: Searching for books
  As a user I want to be able to search for available books so I know what I can loan.

  Scenario: Getting to the search page
    Given the user is on the start page.
    When the user navigates to the book search.
    Then they can see the search form.

  Scenario: Searching for a book by title
    Given the user is on the search page.
    When the user searches for title "Pippi".
    Then they should see "Här kommer Pippi Långstrump" in the results.

  Scenario: Searching for books by author
    Given the user is on the search page.
    When the user searches for author "Dean Koontz".
    Then they should see at least 2 books in the results.
    And they should see "The eyes of darkness" in the results.
    And they should see "Prodigal son" in the results.