package org.example.util;

import org.openqa.selenium.WebDriver;

public class WindowUtil {
    public static void focusWindow(WebDriver driver, String windowHandle) {
        driver.switchTo().window(windowHandle);
    }
}

