package pages;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

public class ProductsPage {
	WebDriver driver;
	public ProductsPage(WebDriver driver) {
		this.driver=driver;
	}
	private By pageTitle = By.className("title");

    private By productList = By.className("inventory_item");

    private By productNames =
            By.className("inventory_item_name");

    private By addToCartButtons =
            By.xpath("//button[contains(@id,'add-to-cart')]");

    private By removeButtons =
            By.xpath("//button[contains(@id,'remove')]");

    private By cartBadge =
            By.className("shopping_cart_badge");

    private By sortDropdown =
            By.className("product_sort_container");

    private By productPrice =
            By.className("inventory_item_price");
    
 // Verify Products Page Displayed
    public boolean isProductsPageDisplayed() {

        return driver.findElement(pageTitle)
                     .getText().equals("Products");
    }
 // Get Total Product Count
    public int getProductCount() {

        List<WebElement> products =
                driver.findElements(productList);

        return products.size();
    }
 // Verify Products Available
    public boolean areProductsDisplayed() {

        return getProductCount() > 0;
    }
 // Add Specific Product
    public void addProductToCart(String productName) {

        String xpath = "//div[text()='" + productName +
                "']/ancestor::div[@class='inventory_item']";

        WebElement product =
                driver.findElement(By.xpath(xpath));

        product.findElement(
                By.xpath(".//button[contains(@id,'add-to-cart')]")
        ).click();
    }
    
 // Add All Products
    public void addAllProductsToCart() {

        List<WebElement> buttons =
                driver.findElements(addToCartButtons);

        for (WebElement button : buttons) {
            button.click();
        }
    }
    
    // Remove Specific Product
    public void removeProductFromCart(String productName) {

        String xpath = "//div[text()='" + productName +
                "']/ancestor::div[@class='inventory_item']";

        WebElement product =
                driver.findElement(By.xpath(xpath));

        product.findElement(
                By.xpath(".//button[contains(@id,'remove')]")
        ).click();
    }
    
 // Remove All Products
    public void removeAllProductsFromCart() {

        List<WebElement> buttons =
                driver.findElements(removeButtons);

        for (WebElement button : buttons) {
            button.click();
        }
    }
 // Get Cart Count
    public String getCartCount() {

        return driver.findElement(cartBadge).getText();
    }

    // Check Cart Badge Displayed
    public boolean isCartBadgeDisplayed() {

        return driver.findElements(cartBadge).size() > 0;
    }
    
    public void sortProducts(String sortOption) {

        Select select = new Select(
                driver.findElement(sortDropdown));

        select.selectByVisibleText(sortOption);
    }

    // Get Product Names
    public List<WebElement> getProductNames() {

        return driver.findElements(productNames);
    }

    // Get First Product Name
    public String getFirstProductName() {

        return driver.findElements(productNames)
                     .get(0).getText();
    }

    // Get First Product Price
    public String getFirstProductPrice() {

        return driver.findElements(productPrice)
                     .get(0).getText();
    }
 // Click Specific Product
    public void clickProduct(String productName) {

        String xpath = "//div[contains(@class,'inventory_item_name') " +
                "and normalize-space()='" + productName + "']";

        driver.findElement(By.xpath(xpath)).click();
    }

    // Get Product Price
    public String getProductPrice() {

        return driver.findElement(productPrice).getText();
    }
}
