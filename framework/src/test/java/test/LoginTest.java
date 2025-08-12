package test;

import org.testng.annotations.Listeners;

import org.testng.annotations.Test;

import base.BaseClass;
import pages.AddToCart;
import pages.HomePage;
import pages.LoginPage;
import pages.PaymentPage;

@Listeners(utility.ListenersClass.class)
public class LoginTest extends BaseClass{
	 @Test
	    public void fullShoppingFlow() throws InterruptedException {
	        LoginPage login = new LoginPage(driver);
	        HomePage home = new HomePage(driver);
	        AddToCart cart = new AddToCart(driver);
	        PaymentPage payment = new PaymentPage(driver);

	        login.login(prop.getProperty("username"), prop.getProperty("password"));
	        home.searchProduct("laptop");
	        cart.addFirstProductToCart();
	        payment.proceedToCheckout();
	    }
	}

