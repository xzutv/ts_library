package se.yrgo.integrations.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

/**
 * Page Object för söksidan (Book Search).
 * Följer Page Object Model best practice för Selenium.
 */
public class SearchPage {
    private final WebDriver driver;
    private final WebDriverWait wait;

    private final By searchForm = By.tagName("form");
    private final By titleInput = By.cssSelector("input[placeholder='Title']");
    private final By authorInput = By.cssSelector("input[placeholder='Author']");
    private final By isbnInput = By.cssSelector("input[placeholder='ISBN']");
    private final By searchButton = By.cssSelector("input[type='submit']");
    private final By resultsTable = By.cssSelector("table");
    private final By resultRows = By.cssSelector("tbody tr");

    public SearchPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public boolean isSearchFormDisplayed() {
        WebElement form = wait.until(ExpectedConditions.visibilityOfElementLocated(searchForm));
        return form.isDisplayed();
    }

    public WebElement getSearchForm() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(searchForm));
    }

    public void searchByTitle(String title) {
        WebElement titleField = wait.until(ExpectedConditions.visibilityOfElementLocated(titleInput));
        titleField.clear();
        titleField.sendKeys(title);

        WebElement button = driver.findElement(searchButton);
        button.click();
    }

    public void searchByAuthor(String author) {
        WebElement authorField = wait.until(ExpectedConditions.visibilityOfElementLocated(authorInput));
        authorField.clear();
        authorField.sendKeys(author);

        WebElement button = driver.findElement(searchButton);
        button.click();
    }

    public boolean isBookInResults(String bookTitle) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(resultsTable));
        String pageSource = driver.getPageSource();
        return pageSource.contains(bookTitle);
    }

    public int getNumberOfResults() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(resultsTable));
        List<WebElement> rows = driver.findElements(resultRows);
        return rows.size();
    }
}