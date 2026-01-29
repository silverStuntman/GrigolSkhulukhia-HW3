package tests;

import base.BaseTest;
import io.qameta.allure.*;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.FormPage;

@Epic("UI Tests")
@Feature("Forms")
public class FormTests extends BaseTest {

    @Test(description = "Verify form submission")
    @Story("User can submit automation form")
    @Severity(SeverityLevel.NORMAL)
    public void testFormSubmission() {

        FormPage formPage = new FormPage(driver);

        formPage.open();
        formPage.setFirstName("Giorgi");
        formPage.setLastName("Vanishvili");
        formPage.setEmail("giorgi@test.com");
        formPage.selectMaleGender();
        formPage.setPhone("1234567890");
        formPage.setDOB("10 Jan 2000");
        formPage.addSubject("Maths");
        formPage.selectReading();
        formPage.setAddress("Tbilisi, Georgia");
        formPage.selectState();
        formPage.selectCity();
        formPage.submit();

        String tableText = formPage.getResultTableText();

        Assert.assertTrue(tableText.contains("Giorgi Vanishvili"));
        Assert.assertTrue(tableText.contains("giorgi@test.com"));
    }
}