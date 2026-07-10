package pages;

import java.time.Duration;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.ElementClickInterceptedException;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class EnterprisePage {

    WebDriver driver;
    WebDriverWait wait;

    public EnterprisePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    By enterprise = By.linkText("For Enterprise");

    By firstName = By.id("FirstName");
    By lastName = By.id("LastName");
    By email = By.id("Email");
    By phoneNo = By.id("Phone");
    By submit = By.cssSelector("button.mktoButton[type='submit']");

    By errorMsg = By.id("ValidMsgEmail");

    public void navigate() {
        wait.until(ExpectedConditions.elementToBeClickable(enterprise)).click();
    }

    public void fillForm() {

        driver.findElement(firstName).sendKeys("John");

        driver.findElement(lastName).sendKeys("Doe");

        driver.findElement(email).sendKeys("abc@");

        driver.findElement(phoneNo).sendKeys("9832938748");
    }

    public void submitForm() {

        WebElement submitBtn = wait.until(ExpectedConditions.presenceOfElementLocated(submit));

        // Scroll button to center of screen
        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].scrollIntoView({block: 'center', inline: 'nearest'});",
                submitBtn
        );

        // Wait again after scrolling
        submitBtn = wait.until(ExpectedConditions.elementToBeClickable(submit));

        try {
            submitBtn.click();
        } catch (ElementClickInterceptedException e) {
            // Fallback if normal Selenium click is blocked by overlay/sticky header
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", submitBtn);
        }
    }

    public void captureErrorScreenshot() throws IOException {
    	    WebElement errorElement = wait.until(ExpectedConditions.visibilityOfElementLocated(errorMsg));
    	    System.out.println("Validation message: " + errorElement.getText());
    	    String timestamp = LocalDateTime.now()
    	            .format(DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss"));

    	    File screenshot = ((TakesScreenshot) driver)
    	            .getScreenshotAs(OutputType.FILE);

    	    Files.copy(
    	            screenshot.toPath(),
    	            new File("error_" + timestamp + ".png").toPath()
    	    );
    }

}