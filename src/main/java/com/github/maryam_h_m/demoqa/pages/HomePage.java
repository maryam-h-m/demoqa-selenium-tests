package com.github.maryam_h_m.demoqa.pages;

import org.openqa.selenium.WebDriver;

public class HomePage {

    protected WebDriver driver;
    private static final String URL = "https://demoqa.com/";

    public HomePage(WebDriver driver) {
        this.driver = driver;
    }

    public void open() {
        driver.get(URL);
    }

}

