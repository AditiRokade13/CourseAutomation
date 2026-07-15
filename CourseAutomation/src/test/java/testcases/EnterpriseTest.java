package testcases;

import static org.testng.Assert.fail;

import java.io.IOException;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.EnterprisePage;

public class EnterpriseTest extends BaseTest {

    private static final Logger logger = LogManager.getLogger(EnterpriseTest.class);

    EnterprisePage enterprise;

    @BeforeClass
    public void initTest() {
        logger.info("Initializing EnterpriseTest");

        setup();
        logger.info("Driver setup completed");

        enterprise = new EnterprisePage(driver);
        logger.info("EnterprisePage object created");
    }

    @Test(priority = 1)
    public void navigateToEnterprisePageTest() {
        logger.info("Starting navigateToEnterprisePageTest");

        enterprise.navigate();

        logger.info("Navigation to Enterprise page completed");
        
    }

    @Test(priority = 2, dependsOnMethods = "navigateToEnterprisePageTest")
    public void fillEnterpriseFormTest() {
        logger.info("Starting fillEnterpriseFormTest");

        enterprise.fillForm();

        logger.info("Enterprise form filled successfully");
    }

    @Test(priority = 3, dependsOnMethods = "fillEnterpriseFormTest")
    public void submitEnterpriseFormTest() {
        logger.info("Starting submitEnterpriseFormTest");

        enterprise.submitForm();

        logger.info("Enterprise form submitted successfully");
        
    }
    
    @Test(priority = 4, dependsOnMethods = "submitEnterpriseFormTest")
    public void captureErrorScreenshotTest() throws IOException
    {
    	enterprise.captureErrorScreenshot();
        logger.info("Screenshot captured successfully for error message");
    }

    @AfterClass
    public void closeBrowser() {
        logger.info("Closing browser after EnterpriseTest");

        tearDown();

        logger.info("Browser closed successfully");
    }
}