package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class AddToCart {
	WebDriver driver;
    By firstProduct = By.cssSelector(".product-item .product-title a");
    By addToCartButton = By.id("add-to-cart-button-4");

    public AddToCart(WebDriver driver) {
        this.driver = driver;
    }

    public void addFirstProductToCart() throws InterruptedException {
        driver.findElement(firstProduct).click();
        Thread.sleep(2000);
        driver.findElement(addToCartButton).click();
    }
}

