package com.github.maryam_h_m.demoqa.pages;

import com.github.maryam_h_m.demoqa.base.BasePage;
import org.openqa.selenium.WebDriver;

public class HomePage extends BasePage {

    private static final String URL = "https://demoqa.com/";

    public HomePage(WebDriver driver) {
        super(driver);
    }

    public void open() {
        driver.get(URL);
    }

}

