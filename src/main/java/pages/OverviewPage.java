package pages;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class OverviewPage {
	WebDriver driver;

    // Constructor
    public OverviewPage(WebDriver driver) {
        this.driver = driver;
    }

    // ================= LOCATORS =================

    private By pageTitle = By.className("title");

    private By cartItems = By.className("cart_item");

    private By productNames =
            By.className("inventory_item_name");

    private By itemPrices =
            By.className("inventory_item_price");

    private By itemTotal =
            By.className("summary_subtotal_label");

    private By tax =
            By.className("summary_tax_label");

    private By total =
            By.className("summary_total_label");

    private By finishButton = By.id("finish");

    private By cancelButton = By.id("cancel");

    // ================= 1. VERIFY OVERVIEW PAGE =================

    public boolean isOverviewPageDisplayed() {

        return driver.findElement(pageTitle)
                     .getText().equals("Checkout: Overview");
    }

    // ================= 2. VERIFY SELECTED PRODUCTS =================

    // Get Total Products
    public int getProductCount() {

        List<WebElement> products =
                driver.findElements(cartItems);

        return products.size();
    }

    // Get Product Names
    public List<WebElement> getProductNames() {

        return driver.findElements(productNames);
    }

    // Verify Specific Product
    public boolean isProductDisplayed(String productName) {

        for (WebElement product : getProductNames()) {

            if (product.getText().equals(productName)) {
                return true;
            }
        }

        return false;
    }

    // Get Product Price
    public List<WebElement> getProductPrices() {

        return driver.findElements(itemPrices);
    }

    // ================= 3. VERIFY ITEM TOTAL =================

    public String getItemTotal() {

        return driver.findElement(itemTotal).getText();
    }

    // ================= 4. VERIFY TAX =================

    public String getTax() {

        return driver.findElement(tax).getText();
    }

    // ================= 5. VERIFY FINAL TOTAL =================

    public String getFinalTotal() {

        return driver.findElement(total).getText();
    }

    // ================= 6. FINISH ORDER =================

    public void clickFinish() {

        driver.findElement(finishButton).click();
    }

    // ================= 7. CANCEL ORDER =================

    public void clickCancel() {

        driver.findElement(cancelButton).click();
    }
}
