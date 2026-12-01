package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class OrderCompletePage {
	WebDriver driver;

    // Constructor
    public OrderCompletePage(WebDriver driver) {
        this.driver = driver;
    }

    // Locators
    private By pageTitle = By.className("title");

    private By confirmationMessage =
            By.className("complete-header");

    private By successMessage =
            By.className("complete-text");

    private By backHomeButton =
            By.id("back-to-products");

    // Verify Order Complete Page
    public boolean isOrderCompletePageDisplayed() {
        return driver.findElement(pageTitle)
                .getText().equals("Checkout: Complete!");
    }

    // Get Confirmation Message
    public String getConfirmationMessage() {
        return driver.findElement(confirmationMessage)
                .getText();
    }

    // Get Success Message
    public String getSuccessMessage() {
        return driver.findElement(successMessage)
                .getText();
    }

    // Verify Back Home Button
    public boolean isBackHomeButtonDisplayed() {
        return driver.findElement(backHomeButton)
                .isDisplayed();
    }

    // Click Back Home
    public void clickBackHome() {
        driver.findElement(backHomeButton).click();
    }
}
