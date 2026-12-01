package ecommerce.com.SaucedemoPOM;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.LoginPage;
import pages.ProductsPage;

public class ProductsTest extends BaseTest {
	LoginPage loginPage;
	ProductsPage productPage;
	
	// Login before every test
    @BeforeMethod
    public void loginToApplication() {

        loginPage = new LoginPage(driver);

        loginPage.login("standard_user", "secret_sauce");

        productPage = new ProductsPage(driver);
    }
 // TC01 - Verify Products Page Displayed
    @Test
    public void verifyProductsPageDisplayed() {

        Assert.assertTrue(
                productPage.isProductsPageDisplayed(),
                "Products Page is not displayed"
        );
    }
 // TC02 - Verify Total Products Count
    @Test
    public void verifyProductCount() {

        int actualCount = productPage.getProductCount();

        Assert.assertEquals(
                actualCount, 6,
                "Product count is incorrect"
        );
    }
 // TC03 - Verify Products Available
    @Test
    public void verifyProductsDisplayed() {

        Assert.assertTrue(
                productPage.areProductsDisplayed(),
                "Products are not displayed"
        );
    }
 // TC04 - Add Specific Product To Cart
    @Test
    public void verifyAddProductToCart() {

        productPage.addProductToCart("Sauce Labs Backpack");

        Assert.assertTrue(
                productPage.isCartBadgeDisplayed(),
                "Cart badge is not displayed"
        );

        Assert.assertEquals(
                productPage.getCartCount(), "1",
                "Product was not added to cart"
        );
    }
 // TC05 - Add All Products To Cart
    @Test
    public void verifyAddAllProductsToCart() {

        productPage.addAllProductsToCart();

        Assert.assertEquals(
                productPage.getCartCount(), "6",
                "All products were not added"
        );
    }
 // TC06 - Remove Specific Product From Cart
    @Test
    public void verifyRemoveProductFromCart() {

        productPage.addProductToCart("Sauce Labs Backpack");

        productPage.removeProductFromCart("Sauce Labs Backpack");

        Assert.assertFalse(
                productPage.isCartBadgeDisplayed(),
                "Product was not removed from cart"
        );
    }
 // TC07 - Remove All Products From Cart
    @Test
    public void verifyRemoveAllProductsFromCart() {

        productPage.addAllProductsToCart();

        productPage.removeAllProductsFromCart();

        Assert.assertFalse(
                productPage.isCartBadgeDisplayed(),
                "All products were not removed"
        );
    }
 // TC08 - Sort Products By Name A to Z
    @Test
    public void verifySortProductsByNameAscending() {

        productPage.sortProducts("Name (A to Z)");

        Assert.assertEquals(
                productPage.getFirstProductName(),
                "Sauce Labs Backpack",
                "Products are not sorted A to Z"
        );
    }

    // TC09 - Sort Products By Name Z to A
    @Test
    public void verifySortProductsByNameDescending() {

        productPage.sortProducts("Name (Z to A)");

        Assert.assertEquals(
                productPage.getFirstProductName(),
                "Test.allTheThings() T-Shirt (Red)",
                "Products are not sorted Z to A"
        );
    }

    // TC10 - Sort Products By Price Low to High
    @Test
    public void verifySortProductsByPriceLowToHigh() {

        productPage.sortProducts("Price (low to high)");

        Assert.assertEquals(
                productPage.getFirstProductName(),
                "Sauce Labs Onesie",
                "Products are not sorted by low price"
        );
    }
 // TC11 - Sort Products By Price High to Low
    @Test
    public void verifySortProductsByPriceHighToLow() {

        productPage.sortProducts("Price (high to low)");

        Assert.assertEquals(
                productPage.getFirstProductName(),
                "Sauce Labs Fleece Jacket",
                "Products are not sorted by high price"
        );
    }

    // TC12 - Verify Product Details Page
    @Test
    public void verifyProductDetails() {

        productPage.clickProduct("Sauce Labs Backpack");

        Assert.assertTrue(
                driver.getCurrentUrl().contains("inventory-item"),
                "Product details page is not displayed"
        );
    }
}
