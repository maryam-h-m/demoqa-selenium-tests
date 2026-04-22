package com.github.maryam_h_m.demoqa.pages;

import com.github.maryam_h_m.demoqa.base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class TextBoxPage extends BasePage {

    private static final String URL = "https://demoqa.com/text-box";

    private final By nameField = By.id("userName");
    private final By emailField = By.id("userEmail");

    private final By submitButton = By.id("submit");

    private final By nameOutput = By.id("name");
    private final By emailOutput = By.id("email");

    // --- Public API ---

    public TextBoxPage(WebDriver driver) {
        super(driver);
    }

    public void open() {
        driver.get(URL);
    }

    public TextBoxPage enterName(String name){
        setField(nameField, name);
        return this;
    }

    public TextBoxPage enterEmail(String email){
        setField(emailField, email);
        return this;
    }

    public TextBoxPage submit(){
        driver.findElement(submitButton).click();
        return this;
    }

    public String getNameOutput(){
        return driver.findElement(nameOutput).getText();
    }

    public String getEmailOutput(){
        return driver.findElement(emailOutput).getText();
    }

    // --- Private Helpers ---

    private void setField (By fieldLocator, String text) {
        WebElement element = driver.findElement(fieldLocator);
        element.clear();
        element.sendKeys(text);
    }

}

