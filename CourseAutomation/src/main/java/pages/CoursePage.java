package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class CoursePage {

    private final WebDriver driver;
    private final WebDriverWait wait;

    public CoursePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(12));
    }

    // Filter button
    private final By filterAndSortBtn = By.xpath("//button[@data-testid='filter-and-sort-button']");
    // Level section
    private final By levelHeader = By.xpath("//span[text()='Level']/ancestor::button");
    // Beginner checkbox label
    private final By beginnerLabel = By.xpath("//label[.//span[text()='Beginner']]");

    
    // Language section
    private final By languageHeader = By.xpath("//span[text()='Language']/ancestor::button");
    // English checkbox label
    private final By englishLabel = By.xpath("//label[.//span[text()='English']]");
    
    
    //Click the View button after selecting filters
    private final By viewButton = By.xpath("//span[contains(text(),'View')]/ancestor::button");

    
    
    private final By courseCards = By.xpath("//li[.//h3[contains(@class,'cds-CommonCard-title')]]");

    // Safe click with wait and JS fallback
    private void safeClick(By locator) {
        try {
            WebElement el = wait.until(ExpectedConditions.elementToBeClickable(locator));
            try {
                el.click();
            } catch (WebDriverException ex) {
                // fallback to JS click
                ((JavascriptExecutor) driver).executeScript("arguments[0].click();", el);
            }
        } catch (TimeoutException e) {
            throw new NoSuchElementException("Element not clickable: " + locator, e);
        }
    }

    public void applyFiltersForBeginnerEnglish() {
        // open filter pane
        safeClick(filterAndSortBtn);

        // expand Level and choose Beginner
        safeClick(levelHeader);
        safeClick(beginnerLabel);

        // expand Language and choose English
        safeClick(languageHeader);
        safeClick(englishLabel);
        
        // ✅ Click View button
        safeClick(viewButton);
        
//        // wait for the course cards to be visible
//        wait.until(ExpectedConditions.numberOfElementsToBeMoreThan(courseCards, 2));
    }

    public void displayFirstTwoCourses() {

        List<WebElement> cards = wait.until(
            ExpectedConditions.visibilityOfAllElementsLocatedBy(courseCards));

        int count = Math.min(2, cards.size());

        for (int i = 0; i < count; i++) {

            WebElement card = cards.get(i);

            String courseName = "";
            String courseRating = "";
            String courseDuration = "";

            try {
                courseName = card.findElement(
                    By.xpath(".//h3[contains(@class,'cds-CommonCard-title')]")
                ).getText();
            } catch (Exception e) {}

            try {
                courseRating = card.findElement(
                    By.xpath(".//span[contains(@class,'css-4s48ix')]")
                ).getText();
            } catch (Exception e) {}

            try {
                courseDuration = card.findElement(
                    By.xpath(".//div[contains(@class,'cds-CommonCard-metadata')]//p")
                ).getText();
            } catch (Exception e) {}

            System.out.println("Course: " + courseName);
            System.out.println("Rating: " + courseRating);
            System.out.println("Duration: " + courseDuration);
            System.out.println("---------------------------");
        }
    }
}