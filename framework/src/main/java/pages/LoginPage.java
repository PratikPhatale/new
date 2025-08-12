package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {
  WebDriver driver;
	By loginlink = By.className("ico-login");
	By email = By.id("Email");
	By passWord = By.id("Password");
	By loginbtn = By.className("button-1 login-button");

public LoginPage(WebDriver driver) {
	this.driver=driver;
}
public void login(String username,String password) {
	driver.findElement(loginlink).click();
	driver.findElement(email).sendKeys(username);
	driver.findElement(passWord).sendKeys(password);
	driver.findElement(loginbtn).click();
}

}