package com.docker.testing.pages;

import org.openqa.selenium.WebDriver;

import com.docker.testing.utils.ConfigReader;

public class LoginPage {

    WebDriver driver;

    public LoginPage(WebDriver driver) {

        this.driver = driver;

    }

    public void openWebsite() {

        driver.get(ConfigReader.getProperty("url"));

    }

    public String getTitle() {

        return driver.getTitle();

    }
}