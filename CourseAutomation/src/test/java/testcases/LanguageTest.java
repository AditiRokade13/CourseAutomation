package testcases;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.LanguagePage;

public class LanguageTest extends BaseTest {

    private static final Logger logger = LogManager.getLogger(LanguageTest.class);

    LanguagePage lang;

    @BeforeClass
    public void initTest() {
        logger.info("Initializing LanguageTest");

        setup();
        logger.info("Driver setup completed");

        lang = new LanguagePage(driver);
        logger.info("LanguagePage object created");
    }

    @Test(priority = 1)
    public void extractLanguagesAndLevelsTest() {
        logger.info("Starting extractLanguagesAndLevelsTest");

        lang.getLanguagesAndLevels();

        logger.info("Languages and levels extracted successfully");
    }

    @AfterClass
    public void closeBrowser() {
        logger.info("Closing browser after LanguageTest");

        tearDown();

        logger.info("Browser closed successfully");
    }
}