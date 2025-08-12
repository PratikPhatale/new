package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class HomePage {
 WebDriver driver;
 
 By searchBox = By.id("small-searchterms");
 By searchButton = By.cssSelector(".search-box-button");

 public HomePage(WebDriver driver) {
     this.driver = driver;
 }

 public void searchProduct(String productName) {
     driver.findElement(searchBox).sendKeys(productName);
     driver.findElement(searchButton).click();
 }

}
