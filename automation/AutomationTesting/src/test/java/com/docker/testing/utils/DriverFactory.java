package com.docker.testing.utils;

import java.net.URL;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.remote.RemoteWebDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class DriverFactory {

    public static WebDriver getDriver() {

        String browser = ConfigReader.getProperty("browser");
        String execution = ConfigReader.getProperty("execution");

        if (browser == null || browser.isEmpty()) {
            throw new RuntimeException("Browser is not specified");
        }

        if ("remote".equalsIgnoreCase(execution)) {

            try {

                ChromeOptions options = new ChromeOptions();

                return new RemoteWebDriver(
                        new URL("http://localhost:4444"),
                        options);

            } catch (Exception e) {
                throw new RuntimeException(e);
            }

        }

        switch (browser.toLowerCase()) {

            case "chrome":
                WebDriverManager.chromedriver().setup();
                return new ChromeDriver();

            case "edge":
                WebDriverManager.edgedriver().setup();
                return new EdgeDriver();

            default:
                throw new RuntimeException("Unsupported browser : " + browser);

        }

    }

}