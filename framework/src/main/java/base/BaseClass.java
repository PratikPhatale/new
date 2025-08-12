package base;

import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeClass;

import utility.ConfigReader;

public class BaseClass {
public WebDriver driver;
public Properties prop;


@BeforeClass
public void setUp() {
	prop = ConfigReader.initProperties();
	driver=new ChromeDriver();
	driver.get("url");
	//driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	driver.manage().window().maximize();
	
	
}

}
