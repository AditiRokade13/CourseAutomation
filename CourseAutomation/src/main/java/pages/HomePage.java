package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class HomePage {

    WebDriver driver;

    public HomePage(WebDriver driver) {
        this.driver = driver;
    }

    // Search Box
    By searchBox = By.xpath("//input[@placeholder='What do you want to learn?']");

    public void searchCourse(String course) {
        driver.findElement(searchBox).sendKeys(course + "\n");
    }
}