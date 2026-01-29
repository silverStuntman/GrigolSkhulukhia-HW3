package pages;

import io.qameta.allure.Step;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class AlertsPage {

    private WebDriver driver;

    private By alertWithTextboxTab = By.xpath("//a[text()='Alert with Textbox ']");
    private By alertButton = By.xpath("//button[contains(text(),'click the button to demonstrate the prompt box')]");
    private By resultText = By.id("demo1");

    public AlertsPage(WebDriver driver) {
        this.driver = driver;
    }

    @Step("Open Alerts page")
    public void open() {
        driver.get("https://demo.automationtesting.in/Alerts.html");
    }

    @Step("Click Alert with Textbox tab")
    public void openTextboxAlert() {
        driver.findElement(alertWithTextboxTab).click();
    }

    @Step("Trigger alert and send text: {text}")
    public void triggerAlertAndSendText(String text) {
        driver.findElement(alertButton).click();
        Alert alert = driver.switchTo().alert();
        alert.sendKeys(text);
        alert.accept();
    }

    @Step("Get alert result text")
    public String getResultText() {
        return driver.findElement(resultText).getText();
    }
}