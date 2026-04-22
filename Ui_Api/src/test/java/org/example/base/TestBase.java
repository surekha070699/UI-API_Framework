package org.example.base;

import org.openqa.selenium.WebDriver;
import org.springframework.beans.factory.annotation.Autowired;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;

public class TestBase extends ApiBase {

    @Autowired
    protected WebDriver driver;

    @BeforeClass
    public void setUpTest() {

    }

    @AfterMethod
    public void cleanUp() {
        if (driver != null) {
            driver.quit();
        }
    }

    @AfterClass
    public void tearDownTest() {
        if (driver != null) {
            driver.quit();
        }
    }
}

