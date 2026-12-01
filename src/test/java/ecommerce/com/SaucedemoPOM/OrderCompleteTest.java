package ecommerce.com.SaucedemoPOM;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.CartPage;
import pages.CheckoutPage;
import pages.LoginPage;
import pages.OrderCompletePage;
import pages.OverviewPage;
import pages.ProductsPage;

public class OrderCompleteTest extends BaseTest {

	    LoginPage loginPage;
	    ProductsPage productsPage;
	    CartPage cartPage;
	    CheckoutPage checkoutPage;
	    OverviewPage overviewPage;
	    OrderCompletePage orderCompletePage;

	    // Complete Checkout Flow
	    @BeforeMethod
	    public void setupOrderComplete() {

	        loginPage = new LoginPage(driver);
	        productsPage = new ProductsPage(driver);
	        cartPage = new CartPage(driver);
	        checkoutPage = new CheckoutPage(driver);
	        overviewPage = new OverviewPage(driver);
	        orderCompletePage = new OrderCompletePage(driver);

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
	                "Aleesha", "Saleem", "682001");

	        checkoutPage.clickContinue();

	        // Finish Order
	        overviewPage.clickFinish();
	    }

	    // Test Case 1: Verify Order Complete Page
	    @Test
	    public void verifyOrderCompletePageDisplayed() {

	        Assert.assertTrue(
	                orderCompletePage.isOrderCompletePageDisplayed(),
	                "Order Complete Page is not displayed");
	    }

	    // Test Case 2: Verify Confirmation Message
	    @Test
	    public void verifyConfirmationMessage() {

	        String actualMessage =
	                orderCompletePage.getConfirmationMessage();

	        Assert.assertEquals(
	                actualMessage,
	                "Thank you for your order!",
	                "Confirmation message is incorrect");
	    }

	    // Test Case 3: Verify Success Message
	    @Test
	    public void verifySuccessMessage() {

	        String actualMessage =
	                orderCompletePage.getSuccessMessage();

	        Assert.assertTrue(
	                actualMessage.contains("Your order has been dispatched"),
	                "Success message is incorrect");
	    }

	    // Test Case 4: Verify Back Home Button
	    @Test
	    public void verifyBackHomeButtonDisplayed() {

	        Assert.assertTrue(
	                orderCompletePage.isBackHomeButtonDisplayed(),
	                "Back Home button is not displayed");
	    }

	    // Test Case 5: Verify Back Home Navigation
	    @Test
	    public void verifyBackHomeNavigation() {

	        orderCompletePage.clickBackHome();

	        Assert.assertTrue(
	                driver.getCurrentUrl().contains("inventory.html"),
	                "User is not navigated to Products Page");
	    }
}

