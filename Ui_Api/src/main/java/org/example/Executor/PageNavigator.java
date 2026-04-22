package org.example.Executor;

import org.example.driver.DriverProvider;
import org.example.util.Config;
import org.openqa.selenium.WebDriver;

public class PageNavigator {
    public static <T> T goToPage(Class<T> pageClass, String path) {
        WebDriver driver = DriverProvider.getWebDriver();
        String url = Config.getBaseUri() + path;
        driver.get(url);
        try {
            return pageClass.getConstructor(WebDriver.class).newInstance(driver);
        } catch (Exception e) {
            throw new RuntimeException("Failed to create page object: " + pageClass.getSimpleName(), e);
        }
    }
}