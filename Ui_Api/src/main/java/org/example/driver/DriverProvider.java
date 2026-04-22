package org.example.driver;

import org.openqa.selenium.WebDriver;

public class DriverProvider {
    private static WebDriver driver;

    public static WebDriver getWebDriver() {
        if (driver == null) {
            driver = LocalDriverManager.getDriver(new ChromeBrowser());
        }
        return driver;
    }

    public static void quitDriver() {
        if (driver != null) {
            driver.quit();
            driver = null;
        }
    }
}

