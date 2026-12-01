package ecommerce.com.SaucedemoPOM;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.CartPage;
import pages.CheckoutPage;
import pages.LoginPage;
import pages.ProductsPage;

public class CheckoutTest extends BaseTest{


	    LoginPage loginPage;
	    ProductsPage productsPage;
	    CartPage cartPage;
	    CheckoutPage checkoutPage;

	    // Login and Navigate to Checkout Before Every Test
	    @BeforeMethod
	    public void setupCheckout() {

	        loginPage = new LoginPage(driver);

	        productsPage = new ProductsPage(driver);

	        cartPage = new CartPage(driver);

	        checkoutPage = new CheckoutPage(driver);

	        // Login
	        loginPage.login("standard_user", "secret_sauce");

	        // Add Product
	        productsPage.addProductToCart("Sauce Labs Backpack");

	        // Open Cart
	        cartPage.openCartPage();

	        // Click Checkout
	        cartPage.clickCheckout();
	    }

	    // TC01 - Verify Checkout Page
	    @Test
	    public void verifyCheckoutPageDisplayed() {

	        Assert.assertTrue(
	                checkoutPage.isCheckoutPageDisplayed(),
	                "Checkout Page is not displayed"
	        );
	    }

	    // TC02 - Verify Valid Checkout Information
	    @Test
	    public void verifyValidCheckoutInformation() {

	        checkoutPage.enterCheckoutInformation(
	                "Aleesha",
	                "Saleem",
	                "682001"
	        );

	        checkoutPage.clickContinue();

	        Assert.assertTrue(
	                driver.getCurrentUrl().contains("checkout-step-two.html"),
	                "Valid checkout information was not accepted"
	        );
	    }

	    // TC03 - Verify Empty First Name
	    @Test
	    public void verifyEmptyFirstName() {

	        checkoutPage.enterCheckoutInformation(
	                "",
	                "Saleem",
	                "682001"
	        );

	        checkoutPage.clickContinue();

	        Assert.assertTrue(
	                checkoutPage.getErrorMessage()
	                        .contains("First Name is required"),
	                "First Name validation message not displayed"
	        );
	    }

	    // TC04 - Verify Empty Last Name
	    @Test
	    public void verifyEmptyLastName() {

	        checkoutPage.enterCheckoutInformation(
	                "Aleesha",
	                "",
	                "682001"
	        );

	        checkoutPage.clickContinue();

	        Assert.assertTrue(
	                checkoutPage.getErrorMessage()
	                        .contains("Last Name is required"),
	                "Last Name validation message not displayed"
	        );
	    }

	    // TC05 - Verify Empty Postal Code
	    @Test
	    public void verifyEmptyPostalCode() {

	        checkoutPage.enterCheckoutInformation(
	                "Aleesha",
	                "Saleem",
	                ""
	        );

	        checkoutPage.clickContinue();

	        Assert.assertTrue(
	                checkoutPage.getErrorMessage()
	                        .contains("Postal Code is required"),
	                "Postal Code validation message not displayed"
	        );
	    }

	    // TC06 - Verify Cancel Checkout
	    @Test
	    public void verifyCancelCheckout() {

	        checkoutPage.clickCancel();

	        Assert.assertTrue(
	                driver.getCurrentUrl().contains("cart.html"),
	                "Cancel checkout navigation failed"
	        );
	    }

}

