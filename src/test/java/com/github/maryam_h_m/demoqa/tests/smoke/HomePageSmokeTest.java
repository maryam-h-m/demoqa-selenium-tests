package com.github.maryam_h_m.demoqa.tests.smoke;

import com.github.maryam_h_m.demoqa.base.BaseTest;
import com.github.maryam_h_m.demoqa.pages.HomePage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class HomePageSmokeTest extends BaseTest {

    @Test
    public void shouldDisplayCorrectHomePageUrl() {

        HomePage homePage = new HomePage(driver);
        homePage.open();

        String currentUrl = driver.getCurrentUrl();

        Assert.assertEquals(currentUrl, "https://demoqa.com/");
    }
}
