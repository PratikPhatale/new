package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class PaymentPage {
	WebDriver driver;
    By cartLink = By.className("ico-cart");
    By checkoutBtn = By.id("checkout");

    public PaymentPage(WebDriver driver) {
        this.driver = driver;
    }

    public void proceedToCheckout() throws InterruptedException {
        driver.findElement(cartLink).click();
        Thread.sleep(2000);
        driver.findElement(checkoutBtn).click();
    }

}
