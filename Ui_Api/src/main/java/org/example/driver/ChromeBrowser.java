package org.example.driver;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class ChromeBrowser implements IBrowserDriver {
    @Override
    public WebDriver createDriver() {
        ChromeOptions options = BrowserConfig.getInstance().getChromeOptions();
        return new ChromeDriver(options);
    }
}

