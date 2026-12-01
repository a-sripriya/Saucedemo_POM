package pages;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class CartPage {
	WebDriver driver;
	public CartPage(WebDriver driver) {
		this.driver=driver;
	}
	private By pageTitle = By.className("title");

    private By cartItems = By.className("cart_item");

    private By cartItemNames =By.className("inventory_item_name");

    private By removeButtons =By.xpath("//button[contains(@id,'remove')]");

    private By continueShoppingButton =By.id("continue-shopping");

    private By checkoutButton =By.id("checkout");
    
    private By cartIcon = By.className("shopping_cart_link");
    
 // Verify Cart Page Displayed
    public boolean isCartPageDisplayed() {

        return driver.findElement(pageTitle)
                     .getText().equals("Your Cart");
    }
 // Open Cart Page
    public void openCartPage() {
        driver.findElement(cartIcon).click();
    }
 // Get Total Cart Items
    public int getCartItemCount() {

        List<WebElement> items =
                driver.findElements(cartItems);

        return items.size();
    }
 // Verify Cart Items Displayed
    public boolean areCartItemsDisplayed() {

        return getCartItemCount() > 0;
    }
 // Get Cart Product Names
    public List<WebElement> getCartItemNames() {

        return driver.findElements(cartItemNames);
    }
    // Verify Specific Product in Cart
    public boolean isProductInCart(String productName) {

        for (WebElement item : getCartItemNames()) {

            if (item.getText().equals(productName)) {
                return true;
            }
        }
        return false;
    }
 // Remove Specific Product
    public void removeCartItem(String productName) {

        String xpath = "//div[@class='cart_item']" +
                "[.//div[@class='inventory_item_name' " +
                "and normalize-space()='" + productName + "']]" +
                "//button[contains(@id,'remove')]";

        driver.findElement(By.xpath(xpath)).click();
    }
 // Remove All Cart Items
    public void removeAllCartItems() {

        while (driver.findElements(removeButtons).size() > 0) {

            driver.findElements(removeButtons)
                  .get(0).click();
        }
    }
 // Click Continue Shopping
    public void clickContinueShopping() {

        driver.findElement(continueShoppingButton).click();
    }
 // Click Checkout
    public void clickCheckout() {

        driver.findElement(checkoutButton).click();
    }
    
}
