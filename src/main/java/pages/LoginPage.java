package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class LoginPage {
    private WebDriver driver;
    private WebDriverWait wait;

    // Locators
    private By emailField = By.id("email");
    private By continueButton = By.xpath("//span[normalize-space()='Continue']");
    private By passwordField = By.id("password");
    private By loginBtn = By.xpath("//button[@type='submit']");

    // Constructor
    public LoginPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    // Login flow
    public void validLogin(String username, String password) {
        // Email step
        wait.until(ExpectedConditions.visibilityOfElementLocated(emailField)).sendKeys(username);
//        wait.until(ExpectedConditions.elementToBeClickable(continueButton)).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(passwordField)).sendKeys(password);
        wait.until(ExpectedConditions.elementToBeClickable(loginBtn)).click();
    }

    public void invalidLogin(String invalid_username, String invalid_password) {
        // Email step
        wait.until(ExpectedConditions.visibilityOfElementLocated(emailField)).sendKeys(invalid_username);
//        wait.until(ExpectedConditions.elementToBeClickable(continueButton)).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(passwordField)).sendKeys(invalid_password);
        wait.until(ExpectedConditions.elementToBeClickable(loginBtn)).click();
    }
}