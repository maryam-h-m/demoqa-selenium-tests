package com.github.maryam_h_m.demoqa.tests.features;

import com.github.maryam_h_m.demoqa.base.BaseTest;
import com.github.maryam_h_m.demoqa.pages.TextBoxPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class TextBoxTest extends BaseTest {

    @Test
    public void shouldSubmitFormAndDisplayOutput() {
        TextBoxPage page = new TextBoxPage(driver);
        page.open();

        String name = "Alex Ohanian";
        String email = "alex.ohanian@gmail.com";

        page.enterName(name);
        page.enterEmail(email);

        page.submit();

        Assert.assertTrue(page.getNameOutput().contains(name));
        Assert.assertTrue(page.getEmailOutput().contains(email));
    }
}
