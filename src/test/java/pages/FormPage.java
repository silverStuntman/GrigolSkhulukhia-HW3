package pages;

import io.qameta.allure.Step;
import org.openqa.selenium.*;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class FormPage {

    private WebDriver driver;

    public FormPage(WebDriver driver) {
        this.driver = driver;
    }

    @Step("Open Form page")
    public void open() {
        driver.get("https://demoqa.com/automation-practice-form");
    }

    @Step("Fill first name: {firstName}")
    public void setFirstName(String firstName) {
        driver.findElement(By.id("firstName")).sendKeys(firstName);
    }

    @Step("Fill last name: {lastName}")
    public void setLastName(String lastName) {
        driver.findElement(By.id("lastName")).sendKeys(lastName);
    }

    @Step("Fill email: {email}")
    public void setEmail(String email) {
        driver.findElement(By.id("userEmail")).sendKeys(email);
    }

    @Step("Select gender: Male")
    public void selectMaleGender() {
        driver.findElement(By.xpath("//label[text()='Male']")).click();
    }

    @Step("Fill phone number: {number}")
    public void setPhone(String number) {
        driver.findElement(By.id("userNumber")).sendKeys(number);
    }

    @Step("Set date of birth: {date}")
    public void setDOB(String date) {
        WebElement dob = driver.findElement(By.id("dateOfBirthInput"));
        dob.sendKeys(Keys.CONTROL + "a");
        dob.sendKeys(date);
        dob.sendKeys(Keys.ENTER);
    }

    @Step("Add subject: {subject}")
    public void addSubject(String subject) {
        WebElement subjectInput = driver.findElement(By.id("subjectsInput"));
        subjectInput.sendKeys(subject);
        subjectInput.sendKeys(Keys.ENTER);
    }

    @Step("Select hobby: Reading")
    public void selectReading() {
        driver.findElement(By.xpath("//label[text()='Reading']")).click();
    }

    @Step("Fill address: {address}")
    public void setAddress(String address) {
        driver.findElement(By.id("currentAddress")).sendKeys(address);
    }

    @Step("Submit form")
    public void submit() {
        WebElement submitBtn = driver.findElement(By.id("submit"));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", submitBtn);
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", submitBtn);
    }

    @Step("Get result table text")
    public String getResultTableText() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement table = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.className("table-responsive"))
        );
        return table.getText();
    }
    @Step("Select state: NCR")
    public void selectState() {
        WebElement state = driver.findElement(By.id("react-select-3-input"));
        state.sendKeys("NCR");
        state.sendKeys(Keys.ENTER);
    }

    @Step("Select city: Delhi")
    public void selectCity() {
        WebElement city = driver.findElement(By.id("react-select-4-input"));
        city.sendKeys("Delhi");
        city.sendKeys(Keys.ENTER);
    }
}