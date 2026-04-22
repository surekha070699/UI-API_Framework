package org.example.driver;

import org.openqa.selenium.chrome.ChromeOptions;

public class BrowserConfig {
    private static BrowserConfig instance;

    private BrowserConfig() {}

    public static BrowserConfig getInstance() {
        if (instance == null) {
            instance = new BrowserConfig();
        }
        return instance;
    }

    public ChromeOptions getChromeOptions() {
        ChromeOptions options = new ChromeOptions();
        // Add custom options here
        return options;
    }
}

