package tests;

import base.BaseTest;
import io.qameta.allure.*;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.AlertsPage;

@Epic("UI Tests")
@Feature("Alerts")
public class AlertTests extends BaseTest {

    @Test(description = "Verify alert textbox input")
    @Story("User can input text into alert")
    @Severity(SeverityLevel.CRITICAL)
    public void testAlertTextBox() {

        AlertsPage alertsPage = new AlertsPage(driver);

        alertsPage.open();
        alertsPage.openTextboxAlert();
        alertsPage.triggerAlertAndSendText("Giorgi Vanishvili");

        String resultText = alertsPage.getResultText();
        Assert.assertTrue(resultText.contains("Giorgi Vanishvili"));
    }
}