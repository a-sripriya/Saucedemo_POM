package ecommerce.com.SaucedemoPOM;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.CartPage;
import pages.LoginPage;
import pages.ProductsPage;

public class CartTest extends BaseTest {
	LoginPage loginPage;
	ProductsPage productsPage;
	CartPage cartPage;
	
	@BeforeMethod
	public void setupcart() {
		loginPage=new LoginPage(driver);
		productsPage=new ProductsPage(driver);
		cartPage=new CartPage(driver);
		loginPage.login("standard_user","secret_sauce");
		productsPage.addProductToCart("Sauce Labs Backpack");
		productsPage.addProductToCart("Sauce Labs Bike Light");
		cartPage.openCartPage();
	}
	
	// TC01 - Verify Cart Page Displayed
    @Test
    public void verifyCartPageDisplayed() {
        Assert.assertTrue(
                cartPage.isCartPageDisplayed(),
                "Cart Page is not displayed"
        );
    }
 // TC02 - Verify Cart Items
    @Test
    public void verifyCartItems() {

        Assert.assertEquals(
                cartPage.getCartItemCount(), 2,
                "Cart item count is incorrect"
        );

        Assert.assertTrue(
                cartPage.isProductInCart("Sauce Labs Backpack"),
                "Backpack is not displayed in cart"
        );

        Assert.assertTrue(
                cartPage.isProductInCart("Sauce Labs Bike Light"),
                "Bike Light is not displayed in cart"
        );
    }
 // TC03 - Remove Specific Cart Item
    @Test
    public void verifyRemoveCartItem() {

        cartPage.removeCartItem("Sauce Labs Backpack");

        Assert.assertEquals(
                cartPage.getCartItemCount(), 1,
                "Cart item was not removed"
        );

        Assert.assertFalse(
                cartPage.isProductInCart("Sauce Labs Backpack"),
                "Removed product is still displayed"
        );
    }
 // TC04 - Remove All Cart Items
    @Test
    public void verifyRemoveAllCartItems() {

        cartPage.removeAllCartItems();

        Assert.assertEquals(
                cartPage.getCartItemCount(), 0,
                "All cart items were not removed"
        );
    }
 // TC05 - Continue Shopping
    @Test
    public void verifyContinueShopping() {

        cartPage.clickContinueShopping();

        Assert.assertTrue(
                driver.getCurrentUrl().contains("inventory.html"),
                "Continue Shopping navigation failed"
        );
    }
    //verifying checkout page displayed
    @Test
    public void verifyCheckout() {

        cartPage.clickCheckout();

        Assert.assertTrue(
                driver.getCurrentUrl().contains("checkout-step-one.html"),
                "Checkout page is not displayed"
        );
    }
}
