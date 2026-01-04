package se.yrgo.integrations.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;


public class StartPage {
    private final WebDriver driver;
    private final WebDriverWait wait;

    private final By findBookButton = By.cssSelector("a.btn.btn-primary[href='/search']");

    public StartPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void clickFindBookButton() {
        WebElement button = wait.until(ExpectedConditions.elementToBeClickable(findBookButton));
        button.click();
    }
}