package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CheckoutPage {
	WebDriver driver;

    // Constructor
    public CheckoutPage(WebDriver driver) {
        this.driver = driver;
    }

    // ================= LOCATORS =================

    private By pageTitle = By.className("title");

    private By firstNameField = By.id("first-name");

    private By lastNameField = By.id("last-name");

    private By postalCodeField = By.id("postal-code");

    private By continueButton = By.id("continue");

    private By cancelButton = By.id("cancel");

    private By errorMessage = By.cssSelector("h3[data-test='error']");

    // ================= 1. ENTER FIRST NAME =================

    public void enterFirstName(String firstName) {

        driver.findElement(firstNameField).clear();

        driver.findElement(firstNameField)
              .sendKeys(firstName);
    }

    // ================= 2. ENTER LAST NAME =================

    public void enterLastName(String lastName) {

        driver.findElement(lastNameField).clear();

        driver.findElement(lastNameField)
              .sendKeys(lastName);
    }

    // ================= 3. ENTER POSTAL CODE =================

    public void enterPostalCode(String postalCode) {

        driver.findElement(postalCodeField).clear();

        driver.findElement(postalCodeField)
              .sendKeys(postalCode);
    }

    // ================= 4. CONTINUE CHECKOUT =================

    public void clickContinue() {

        driver.findElement(continueButton).click();
    }

    // ================= CANCEL CHECKOUT =================

    public void clickCancel() {

        driver.findElement(cancelButton).click();
    }

    // ================= 5. GET ERROR MESSAGE =================

    public String getErrorMessage() {

        return driver.findElement(errorMessage).getText();
    }

    // ================= VERIFY CHECKOUT PAGE =================

    public boolean isCheckoutPageDisplayed() {

        return driver.findElement(pageTitle)
                     .getText().equals("Checkout: Your Information");
    }

    // ================= COMPLETE CHECKOUT FORM =================

    public void enterCheckoutInformation(
            String firstName,
            String lastName,
            String postalCode) {

        enterFirstName(firstName);

        enterLastName(lastName);

        enterPostalCode(postalCode);
    }
}
