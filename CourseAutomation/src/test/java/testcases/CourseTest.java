package testcases;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.CoursePage;
import pages.HomePage;

public class CourseTest extends BaseTest {

    private static final Logger logger = LogManager.getLogger(CourseTest.class);

    HomePage home;
    CoursePage course;

    @BeforeClass()
    public void initTest() {
        logger.info("Initializing CourseTest");

        setup();
        logger.info("Driver setup complete");

        home = new HomePage(driver);
        course = new CoursePage(driver);

        logger.info("Page objects initialized");
    }

    @Test(priority = 1)
    public void searchCourseTest() {
        logger.info("Starting searchCourseTest");

        logger.info("Searching for 'Web Development'");
        home.searchCourse("Web Development");

        logger.info("Search submitted successfully");
    }

    @Test(priority = 2, dependsOnMethods = "searchCourseTest")
    public void applyFiltersTest() {
        logger.info("Starting applyFiltersTest");

        logger.info("Applying Beginner and English filters");
        course.applyFiltersForBeginnerEnglish();

        logger.info("Filters applied successfully");
    }

    @Test(priority = 3, dependsOnMethods = "applyFiltersTest")
    public void displayFirstTwoCoursesTest() {
        logger.info("Starting displayFirstTwoCoursesTest");

        logger.info("Extracting and displaying first two courses");
        course.displayFirstTwoCourses();

        logger.info("Course extraction finished");
        
        tearDown();
    }
}