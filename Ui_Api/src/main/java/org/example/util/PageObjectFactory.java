package org.example.util;

import org.example.driver.DriverProvider;
import org.example.pages.Pages;
import org.openqa.selenium.WebDriver;
import java.lang.reflect.Constructor;

public class PageObjectFactory {
    private static String mainWindowHandle = null;

    public static <T> T loadPage(Pages pageEnum, Class<T> pageClass) {
        WebDriver driver = DriverProvider.getWebDriver();
        T pageInstance = null;

        if (mainWindowHandle == null) {
            mainWindowHandle = driver.getWindowHandle();
        } else {
            WindowUtil.focusWindow(driver, mainWindowHandle);
        }

        try {
            Constructor<T> constructor = pageClass.getConstructor(WebDriver.class);
            String url = Config.getBaseUri() + pageEnum.getPath();
            driver.get(url);
            AlertUtil.acceptIfAlert(driver);
            pageInstance = constructor.newInstance(driver);
        } catch (Exception ex) {
            throw new RuntimeException("Failed to initialize page: " + ex.getMessage(), ex);
        }
        return pageInstance;
    }
}

