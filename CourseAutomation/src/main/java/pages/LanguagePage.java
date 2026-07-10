package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.ElementClickInterceptedException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

public class LanguagePage {

    WebDriver driver;
    WebDriverWait wait;

    public LanguagePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    By exploreButton = By.xpath("//button[@data-testid='megamenu-explore-button']");
    By languageLearningLink = By.xpath("//a[contains(normalize-space(),'Language Learning')]");

    By languageSection = By.xpath("//div[@role='group'][.//h4[contains(normalize-space(),'Language')]]");
    By levelSection = By.xpath("//div[@role='group'][.//h4[contains(normalize-space(),'Level')]]");

    By showMoreLanguageButton = By.cssSelector(
            "button[data-testid='expand-filter-items-button'][aria-label*='Language']"
    );

    public void getLanguagesAndLevels() {

        openLanguageLearningPage();

        clickShowMoreLanguages();

        List<String> languages = getLanguages();

        System.out.println("Total Languages: " + languages.size());

        for (String language : languages) {
            System.out.println(language);
        }

        List<String> levels = getLevels();

        System.out.println("\nTotal Levels: " + levels.size());

        for (String level : levels) {
            System.out.println(level);
        }
    }

    private void openLanguageLearningPage() {

        WebElement explore = wait.until(ExpectedConditions.visibilityOfElementLocated(exploreButton));

        Actions actions = new Actions(driver);
        actions.moveToElement(explore).perform();

        WebElement languageLearning = wait.until(ExpectedConditions.elementToBeClickable(languageLearningLink));
        languageLearning.click();

        wait.until(ExpectedConditions.visibilityOfElementLocated(languageSection));
    }

    private void clickShowMoreLanguages() {

        try {
            WebElement button = wait.until(ExpectedConditions.presenceOfElementLocated(showMoreLanguageButton));

            wait.until(ExpectedConditions.elementToBeClickable(button));

            try {
                button.click();
                System.out.println("Clicked Show More Languages using Selenium click.");
            } catch (ElementClickInterceptedException e) {
                ((JavascriptExecutor) driver).executeScript("arguments[0].click();", button);
                System.out.println("Clicked Show More Languages using JavaScript click.");
            }

            // Wait until more than 4 language checkbox labels are visible
            wait.until(driver -> {
                try {
                    WebElement section = driver.findElement(languageSection);

                    List<WebElement> labels = section.findElements(
                            By.xpath(".//label[.//input[@type='checkbox']]")
                    );

                    return labels.size() > 4;
                } catch (StaleElementReferenceException e) {
                    return false;
                }
            });

        } catch (Exception e) {
            System.out.println("Show More Languages button not found, already expanded, or click failed.");
        }
    }

    private List<String> getLanguages() {

        WebElement section = wait.until(ExpectedConditions.visibilityOfElementLocated(languageSection));

        List<WebElement> languageLabels = section.findElements(
                By.xpath(".//label[.//input[@type='checkbox']]")
        );

        List<String> languages = new ArrayList<>();

        for (WebElement label : languageLabels) {

            String text = label.getText().trim();

            if (!text.isEmpty()) {
                languages.add(text);
            }
        }

        return languages;
    }

    private List<String> getLevels() {

        WebElement section = wait.until(ExpectedConditions.visibilityOfElementLocated(levelSection));

        List<WebElement> levelLabels = section.findElements(
                By.xpath(".//label[.//input[@type='checkbox']]")
        );

        List<String> levels = new ArrayList<>();

        for (WebElement label : levelLabels) {

            String text = label.getText().trim();

            if (!text.isEmpty()) {
                levels.add(text);
            }
        }

        return levels;
    }
}