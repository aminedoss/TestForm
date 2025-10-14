package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class WebFormPage {
    protected WebDriver driver;
    protected WebDriverWait wait;

    public WebFormPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void openWebFormPage() {
        driver.get("https://www.selenium.dev/selenium/web/web-form.html");
    }

    public void enterText(String text) {
        WebElement textField = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.name("my-text"))
        );
        textField.clear();
        textField.sendKeys(text);
    }

    public void enterPassword(String password) {
        WebElement passwordField = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.name("my-password"))
        );
        passwordField.clear();
        passwordField.sendKeys(password);
    }

    public void enterTextArea(String textArea) {
        WebElement area = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.name("my-textarea"))
        );
        area.clear();
        area.sendKeys(textArea);
    }

    public void selectOption(String option) {
        WebElement select = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.name("my-select"))
        );
        select.sendKeys(option);
    }

    public void clickSubmitButton() {
        wait.until(
                ExpectedConditions.elementToBeClickable(By.cssSelector("button[type='submit']"))
        ).click();
    }

    public String getSuccessMessage() {
        WebElement message = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.id("message"))
        );
        return message.getText();
    }
}
