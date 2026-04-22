package org.example.driver;

import org.openqa.selenium.WebDriver;

public class LocalDriverManager {
    public static WebDriver getDriver(IBrowserDriver browserDriver) {
        return browserDriver.createDriver();
    }
}

