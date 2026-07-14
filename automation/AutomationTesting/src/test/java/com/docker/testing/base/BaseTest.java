package com.docker.testing.base;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import com.docker.testing.pages.LoginPage;
import com.docker.testing.utils.DriverFactory;

public class BaseTest {

    protected WebDriver driver;
    protected LoginPage page;

    @BeforeMethod
    public void setup() {
        driver = DriverFactory.getDriver();
        page = new LoginPage(driver);
    }

    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}