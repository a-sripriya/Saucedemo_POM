package ecommerce.com.SaucedemoPOM;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.LoginPage;

public class LoginTest extends BaseTest {
	    LoginPage loginPage;
	    // TC01 - Valid Login
	    @Test
	    public void verifyValidLogin() {
	        loginPage = new LoginPage(driver);
	        loginPage.login("standard_user", "secret_sauce");
	        Assert.assertTrue(
	            driver.getCurrentUrl().contains("inventory.html"),
	            "Valid Login Failed"
	        );
	    }
	    // TC02 - Invalid Login
	    @Test
	    public void verifyInvalidLogin() {
	        loginPage = new LoginPage(driver);
	        loginPage.login("invalid_user", "wrong_password");
	        String actualMessage = loginPage.getErrorMessage();
	        Assert.assertTrue(
	            actualMessage.contains("Username and password do not match"),
	            "Invalid Login Error Message Not Displayed"
	        );
	    }
	    // TC03 - Empty Username
	    @Test
	    public void verifyEmptyUsername() {
	        loginPage = new LoginPage(driver);
	        loginPage.login("", "secret_sauce");
	        String actualMessage = loginPage.getErrorMessage();
	        Assert.assertTrue(
	            actualMessage.contains("Username is required"),
	            "Empty Username Validation Failed"
	        );
	    }
	    // TC04 - Empty Password
	    @Test
	    public void verifyEmptyPassword() {
	        loginPage = new LoginPage(driver);
	        loginPage.login("standard_user", "");
	        String actualMessage = loginPage.getErrorMessage();
	        Assert.assertTrue(
	            actualMessage.contains("Password is required"),
	            "Empty Password Validation Failed"
	        );
	    }
	    // TC05 - Locked Out User
	    @Test
	    public void verifyLockedOutUser() {
	        loginPage = new LoginPage(driver);
	        loginPage.login("locked_out_user", "secret_sauce");
	        String actualMessage = loginPage.getErrorMessage();
	        Assert.assertTrue(
	            actualMessage.contains("Sorry, this user has been locked out"),
	            "Locked Out User Validation Failed"
	        );
	    }
	}
