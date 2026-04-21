package com.github.maryam_h_m.demoqa.tests.smoke;

import com.github.maryam_h_m.demoqa.base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;

public class HomePageSmokeTest extends BaseTest {

    private static final String URL = "https://demoqa.com/";
    @Test
    public void shouldDisplayCorrectHomePageUrl() {

        driver.get(URL);

        String currentUrl = driver.getCurrentUrl();

        Assert.assertEquals(currentUrl, URL);
    }
}
