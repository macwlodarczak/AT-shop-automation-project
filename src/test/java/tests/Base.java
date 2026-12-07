package tests;

import framework.driver.DriverManager;
import framework.utils.DriverSettings;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.openqa.selenium.WebDriver;

public class Base {
    protected WebDriver driver;

    @BeforeEach
    protected void setUp() {
        driver = DriverManager.getDriver("Safari");
        DriverSettings.maximizeWindow(driver);
    }

    @AfterEach
    protected void quitDriver() {
        DriverManager.quitDriver();
    }
}


