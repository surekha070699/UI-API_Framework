package org.example.FktTests;

import org.example.TestApplication;
import org.example.base.TestBase;
import org.example.pages.FlipkartHomePage;
import org.example.Executor.PageNavigator;
import org.example.pages.Pages;
import org.testng.Assert;
import org.testng.annotations.Test;
import org.springframework.boot.test.context.SpringBootTest;

public class HomePageTests extends TestBase {

    @Test
    public void verifyHomePageTitle() {
        FlipkartHomePage homePage = PageNavigator.goToPage(FlipkartHomePage.class, Pages.FLIPKART_HOME.getPath());
        String expectedTitle = "Online Shopping Site for Mobiles, Electronics, Furniture, Grocery, Lifestyle, Books & More. Best Offers!";
        String actualTitle = homePage.getTitle();
        Assert.assertEquals(actualTitle, expectedTitle, "Home page title is incorrect.");
    }



}
