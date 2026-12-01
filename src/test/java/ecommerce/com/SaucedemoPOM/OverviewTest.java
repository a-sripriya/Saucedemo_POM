package ecommerce.com.SaucedemoPOM;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.CartPage;
import pages.CheckoutPage;
import pages.LoginPage;
import pages.OverviewPage;
import pages.ProductsPage;

public class OverviewTest extends BaseTest {

	    LoginPage loginPage;
	    ProductsPage productsPage;
	    CartPage cartPage;
	    CheckoutPage checkoutPage;
	    OverviewPage overviewPage;

	    // Login and Navigate to Overview Page
	    @BeforeMethod
	    public void setupOverview() {

	        loginPage = new LoginPage(driver);
	        productsPage = new ProductsPage(driver);
	        cartPage = new CartPage(driver);
	        checkoutPage = new CheckoutPage(driver);
	        overviewPage = new OverviewPage(driver);

	        // Login
	        loginPage.login("standard_user", "secret_sauce");

	        // Add Product
	        productsPage.addProductToCart("Sauce Labs Backpack");

	        // Open Cart
	        cartPage.openCartPage();

	        // Checkout
	        cartPage.clickCheckout();

	        // Enter Checkout Information
	        checkoutPage.enterCheckoutInformation(
	                "Aleesha",
	                "Saleem",
	                "682001"
	        );

	        // Continue
	        checkoutPage.clickContinue();
	    }

	    // TC01 - Verify Overview Page
	    @Test
	    public void verifyOverviewPageDisplayed() {

	        Assert.assertTrue(
	                overviewPage.isOverviewPageDisplayed(),
	                "Overview page is not displayed"
	        );
	    }

	    // TC02 - Verify Selected Products
	    @Test
	    public void verifySelectedProducts() {

	        Assert.assertEquals(
	                overviewPage.getProductCount(),
	                1,
	                "Product count is incorrect"
	        );

	        Assert.assertTrue(
	                overviewPage.isProductDisplayed("Sauce Labs Backpack"),
	                "Selected product is not displayed"
	        );
	    }

	    // TC03 - Verify Item Total
	    @Test
	    public void verifyItemTotal() {

	        String actualItemTotal = overviewPage.getItemTotal();

	        Assert.assertEquals(
	                actualItemTotal,
	                "Item total: $29.99",
	                "Item total is incorrect"
	        );
	    }

	    // TC04 - Verify Tax
	    @Test
	    public void verifyTax() {

	        String actualTax = overviewPage.getTax();

	        Assert.assertEquals(
	                actualTax,
	                "Tax: $2.40",
	                "Tax amount is incorrect"
	        );
	    }

	    // TC05 - Verify Final Total
	    @Test
	    public void verifyFinalTotal() {

	        String actualTotal = overviewPage.getFinalTotal();

	        Assert.assertEquals(
	                actualTotal,
	                "Total: $32.39",
	                "Final total is incorrect"
	        );
	    }

	    // TC06 - Verify Finish Order
	    @Test
	    public void verifyFinishOrder() {

	        overviewPage.clickFinish();

	        Assert.assertTrue(
	                driver.getCurrentUrl().contains("checkout-complete.html"),
	                "Order completion page is not displayed"
	        );
	    }

}

