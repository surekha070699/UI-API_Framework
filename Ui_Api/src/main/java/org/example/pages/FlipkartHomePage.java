package org.example.pages;

import org.openqa.selenium.WebDriver;

public class FlipkartHomePage extends BasePage {
    public FlipkartHomePage(WebDriver driver) {
        super(driver);
    }
    public String getTitle() {
        return driver.getTitle();
    }
}

